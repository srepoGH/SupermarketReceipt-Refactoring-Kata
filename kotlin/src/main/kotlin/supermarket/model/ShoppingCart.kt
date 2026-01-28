package supermarket.model

import java.util.ArrayList
import java.util.HashMap

class ShoppingCart {

    private val items = mutableListOf<ProductQuantity>()
    private val productQuantities: MutableMap<Product, Double> = HashMap()


    internal fun getItems(): List<ProductQuantity> {
        return ArrayList(items)
    }

    internal fun addItem(product: Product) {
        this.addItemQuantity(product, 1.0)
    }

    internal fun getProductQuantities(): Map<Product, Double> {
        return productQuantities
    }


    fun addItemQuantity(product: Product, quantity: Double) {
        items.add(ProductQuantity(product, quantity))
        productQuantities[product] = (productQuantities[product] ?: 0.0) + quantity
    }

    internal fun handleOffers(receipt: Receipt, offers: Map<Product, Offer>, catalog: SupermarketCatalog) {
        var discount: Discount? = null
        var offerGroupSize = 1

        for ((product, quantity) in getProductQuantities()) {
            offers[product]?.let { offer ->
//                val offer = offers[product]
                val unitPrice = catalog.getUnitPrice(product)

                when (offer.offerType) {
                    SpecialOfferType.ThreeForTwo -> {
                        if (quantity < 3) null
                        else {
                            val groupSize = 3
                            val discountAmount = calculateDiscount(unitPrice, quantity, 2.0, groupSize)
                            discount = Discount(product, "3 for 2", discountAmount)
                        }
                    }

                    SpecialOfferType.TwoForAmount -> {
                        if (quantity < 2) null
                        else {
                            val groupSize = 2
                            val discountAmount = calculateDiscount(unitPrice, quantity, offer.offerAmount, groupSize)

                            discount = Discount(product, "2 for ${offer.offerAmount}", discountAmount)
                        }
                    }

                    SpecialOfferType.FiveForAmount -> {
                        if (quantity < 5) null
                        else {
                            val groupSize = 5
                            val discountAmount = calculateDiscount(unitPrice, quantity, offer.offerAmount, groupSize)
                            discount =
                                Discount(
                                    product,
                                    offerGroupSize.toString() + " for " + offer.offerAmount,
                                    discountAmount
                                )
                        }
                    }

                    SpecialOfferType.TenPercentDiscount -> {
                        discount =
                            Discount(
                                product,
                                offer.offerAmount.toString() + "% off",
                                quantity * unitPrice * offer.offerAmount / 100.0
                            )
                    }
                }
            }

            discount?.let {
                receipt.addDiscount(it)
            }
        }
    }

    //    for (product in getProductQuantities().keys)
//    {
//        val quantity = productQuantities[product]!!
//        if (offers.containsKey(product)) {
//            val offer = offers[product]!!
//            val unitPrice = catalog.getUnitPrice(product)
//            val quantityAsInt = quantity.toInt()
//            var discount: Discount? = null
//            var offerGroupSize = 1
//            if (offer.offerType === SpecialOfferType.ThreeForTwo) {
//                offerGroupSize = 3
//
//            } else if (offer.offerType === SpecialOfferType.TwoForAmount) {
//                offerGroupSize = 2
//                if (quantityAsInt >= 2) {
//                    val total = offer.offerAmount * (quantityAsInt / offerGroupSize) + quantityAsInt % 2 * unitPrice
//                    val discountN = unitPrice * quantity - total
//                    discount = Discount(product, "2 for " + offer.offerAmount, discountN)
//                }
//
//            }
//            if (offer.offerType === SpecialOfferType.FiveForAmount) {
//                offerGroupSize = 5
//            }
//            val numberOfXs = quantityAsInt / offerGroupSize
//            if (offer.offerType === SpecialOfferType.ThreeForTwo && quantityAsInt > 2) {
//                val discountAmount =
//                    quantity * unitPrice - (numberOfXs.toDouble() * 2.0 * unitPrice + quantityAsInt % 3 * unitPrice)
//                discount = Discount(product, "3 for 2", discountAmount)
//            }
//            if (offer.offerType === SpecialOfferType.TenPercentDiscount) {
//                discount =
//                    Discount(
//                        product,
//                        offer.offerAmount.toString() + "% off",
//                        quantity * unitPrice * offer.offerAmount / 100.0
//                    )
//            }
//            if (offer.offerType === SpecialOfferType.FiveForAmount && quantityAsInt >= 5) {
//                val discountTotal =
//                    unitPrice * quantity - (offer.offerAmount * numberOfXs + quantityAsInt % 5 * unitPrice)
//                discount = Discount(product, offerGroupSize.toString() + " for " + offer.offerAmount, discountTotal)
//            }
//            if (discount != null)
//                receipt.addDiscount(discount)
//        }
//
//    }
    fun calculateDiscount(unitPrice: Double, quantity: Double, offerAmount: Double, groupSize: Int): Double {
        val numberOfOfferGroups = quantity / 3
        val reminder = quantity % 3
        return (numberOfOfferGroups * offerAmount + reminder) * unitPrice
    }
}
