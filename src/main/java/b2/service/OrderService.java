package b2.service;

import b2.model.entity.Order;
import b2.model.entity.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private SessionFactory sessionFactory;

    public void cancelOrder(Long orderId) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Order order = session.find(Order.class, orderId);
            if (order == null) {
                throw new Exception("Đơn hàng không tồn tại!");
            }

            order.setStatus("CANCELLED");
            session.merge(order);

            Product product = session.find(Product.class, order.getProductId());
            if (product == null) {
                throw new Exception("Sản phẩm không tồn tại!");
            }
            product.setStock(product.getStock() + order.getQuantity());
            session.merge(product);

            transaction.commit();
            System.out.println("Hủy đơn hàng thành công và đã hoàn kho!");

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}
