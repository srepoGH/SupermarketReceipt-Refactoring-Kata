package supermarket.model

class Offer(
    internal var offerType: SpecialOfferType,
    internal val product: Product,
    internal var offerAmount: Double
)
