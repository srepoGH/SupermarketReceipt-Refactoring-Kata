package supermarket.model

import java.util.*

class Receipt {
    private val items = mutableListOf<ReceiptItem>()
    private val discounts = mutableListOf<Discount>()

    val totalPrice: Double?
        get() {
            return items.sumOf { it.totalPrice } - discounts.sumOf { it.discountAmount }
        }

    fun addProduct(product: Product, quantity: Double, price: Double) {
        items.add(
            ReceiptItem(
                product,
                quantity,
                price,
                quantity * price
            )
        )
    }

    fun getItems(): List<ReceiptItem> {
        return items.toList()
    }

    fun addDiscount(discount: Discount) {
        this.discounts.add(discount)
    }

    fun getDiscounts(): List<Discount> {
        return discounts
    }
}
