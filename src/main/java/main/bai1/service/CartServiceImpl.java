package main.bai1.service;

import com.example.cart.dto.AddCartItemRequest;
import com.example.cart.entity.CartItem;
import com.example.cart.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {
    private final CartItemRepository cartItemRepository;

    @Override
    public CartItem addToCart(AddCartItemRequest request) {
        log.info(
                "Nhận request thêm vào giỏ hàng: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        if (request.getQuantity() <= 0) {
            log.warn(
                    "Quantity không hợp lệ: userId={}, productId={}, quantity={}",
                    request.getUserId(),
                    request.getProductId(),
                    request.getQuantity()
            );

            throw new IllegalArgumentException("Quantity phải lớn hơn 0");
        }

        if (request.getProductId().trim().isEmpty()) {
            log.warn(
                    "ProductId rỗng: userId={}, quantity={}",
                    request.getUserId(),
                    request.getQuantity()
            );

            throw new IllegalArgumentException("ProductId không được rỗng");
        }

        CartItem cartItem = cartItemRepository
                .findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                )
                .map(item -> {
                    item.setQuantity(item.getQuantity() + request.getQuantity());

                    log.info(
                            "Cộng dồn số lượng sản phẩm: productId={}, oldQuantity={}, addQuantity={}, newQuantity={}",
                            item.getProductId(),
                            item.getQuantity() - request.getQuantity(),
                            request.getQuantity(),
                            item.getQuantity()
                    );

                    return item;
                })
                .orElseGet(() -> {
                    log.info(
                            "Tạo mới sản phẩm trong giỏ hàng: userId={}, productId={}",
                            request.getUserId(),
                            request.getProductId()
                    );

                    return CartItem.builder()
                            .userId(request.getUserId())
                            .productId(request.getProductId())
                            .quantity(request.getQuantity())
                            .build();
                });

        CartItem savedItem = cartItemRepository.save(cartItem);

        log.info(
                "Lưu giỏ hàng thành công: id={}, userId={}, productId={}, quantity={}",
                savedItem.getId(),
                savedItem.getUserId(),
                savedItem.getProductId(),
                savedItem.getQuantity()
        );

        return savedItem;
    }

    @Override
    public List<CartItem> getCartByUserId(String userId) {
        log.info("Lấy giỏ hàng của userId={}", userId);
        return cartItemRepository.findByUserId(userId);
    }

    @Override
    public CartItem update(Long id, Integer quantity) {
        log.info("Cập nhật quantity cho cartItemId={}, quantity={}", id, quantity);
        CartItem item = cartItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy cart item"));

        item.setQuantity(quantity);

        return cartItemRepository.save(item);
    }

    @Override
    public void delete(Long id) {
        log.info("Xóa cart item id={}", id);

        cartItemRepository.deleteById(id);
    }

    @Override
    public List<CartItem> findAll() {
        log.info("Lấy toàn bộ cart items");

        return cartItemRepository.findAll();
    }
}