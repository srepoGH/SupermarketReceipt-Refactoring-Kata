package supermarket.model


class Teller(private val catalog: SupermarketCatalog) {
    private val offers = mutableMapOf<Product, Offer>()

    fun addSpecialOffer(
        offerType: SpecialOfferType,
        product: Product,
        amount: Double
    ) {
        offers[product] = Offer(offerType, product, amount)
    }

    fun checksOutArticlesFrom(cart: ShoppingCart): Receipt {
        val receipt = Receipt()
        cart.getItems().forEach { productQuantity ->
            val product = productQuantity.product
            val quantity = productQuantity.quantity
            val unitPrice = this.catalog.getUnitPrice(product)
            receipt.addProduct(
                product,
                quantity,
                unitPrice
            )
        }
        cart.handleOffers(receipt, offers, this.catalog)
        return receipt
    }

}
