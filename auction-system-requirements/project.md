# Auction system

## Introduction

Specification of functional requirements as part of computerisation of the product sale process based on the auction mechanism.

## Business processes

---
<a id="bc1"></a>
### BC1: Auction sale

**Actors:** [Seller](#ac1), [Buyer](#ac2)

**Description:** Business process describing a sale by the auction mechanism.

**Main scenario:**
1. [Seller](#ac1) offers the product at an auction. ([BR3](#br3)) ([BR7](#br7)) ([UC1](#uc1))
2. [Buyer](#ac2) offers a bid for the product that is higher than the currently highest bid. ([BR1](#br1)) ([BR3](#br3)) ([UC2](#uc2))
3. [Buyer](#ac2) wins the auction ([BR2](#br2)) ([BR6](#br6)) ([BR7](#br7)) ([UC3](#uc3))
4. [Buyer](#ac2) transfers the amount due to the Seller. ([UC4](#uc4))
5. [Seller](#ac1) transfers the product to the Buyer. ([UC5](#uc5)) ([BR4](#br4))

**Alternative scenarios:** 

2.A. Buyer's bid has been outbid and [Buyer](#ac2) wants to outbid the current highest bid.
* 2.A.1. Continue at step 2.

3.A. Auction time has elapsed and [Buyer](#ac2) has lost the auction. ([BR2](#br2)) ([BR3](#br3))
* 3.A.1. End of use case.

---

## Actors

<a id="ac1"></a>
### AC1: Seller

A person offering goods at an auction.

<a id="ac2"></a>
### AC2: Buyer

A person intending to purchase a product at an auction.

## User level use cases

### Actors and their goals 

[Seller](#ac1):
* [UC1](#uc1): Offering a product at an auction
* [UC3](#uc3): Receiving auction outcome notification
* [UC4](#uc4): Receiving money from [Buyer](#ac2)
* [UC5](#uc5): Transferring a product to [Buyer](#ac2)
* [UC6](#uc6): Withdrawing a product from auction
* [UC10](#uc10): List auction details
* [UC11](#uc11): List product details

[Buyer](#ac2):
* [UC2](#uc2): Bidding on a product
* [UC3](#uc3): Receiving auction outcome notification
* [UC4](#uc4): Transferring money to [Seller](#ac1)
* [UC5](#uc5): Receiving a product from [Seller](#ac1)
* [UC7](#uc7): Modifying a bid
* [UC8](#uc8): Withdraw a bid
* [UC9](#uc9): Withdraw a payment
* [UC10](#uc10): List auction details
* [UC11](#uc11): List product details
* [UC12](#uc12): List payment details

---
<a id="uc1"></a>
### UC1: Offering a product at an auction

**Actors:** [Seller](#ac1)

**Main scenario:**
1. [Seller](#ac1) reports to the system the willingness to offer the product up at an auction.
2. System asks for the product data and initial price.
3. [Seller](#ac1) provides product data and the initial price. ([BR7](#br7))
4. System verifies data correctness.
5. System informs that the product has been successfully put up for auction. ([BR3](#br3))

**Alternative scenarios:** 

4.A. Incorrect or incomplete product data has been entered.
* 4.A.1. System informs about incorrectly entered data.
* 4.A.2. Continue at step 2.

---

<a id="uc2"></a>
### UC2: Bidding on a product

**Actors:** [Buyer](#ac2)

**Main scenario:**
1. [Buyer](#ac2) reports to a system a willingness to make a bid.
2. System checks if an auction is still active. ([BR3](#br3))
3. [Buyer](#ac2) provides an offer for a product.
4. System checks if [Buyer](#ac2)'s offer is valid. ([BR1](#br1)) 
5. System updates the current highest bid.

**Alternative scenarios:** 

2.A. Time of the auction elapsed.
* 2.A.1. End of use case.

4.A. The bid is not greater by at least 1.00 Euro than the current highest bid.  ([BR1](#br1))
* 4.A.1. Informs about invalid entered bid.
* 4.A.2. Continue at step 3. 

---

<a id="uc3"></a>
### UC3: Receiving auction outcome notification

**Actors:** [Seller](#ac1), [Buyer](#ac2)

**Main scenario:**
1. System automatically ends an auction when predefined amount of time elapsed. ([BR3](#br3)) ([BR6](#br6)) ([BR7](#br7))
2. System selects a winner. ([BR2](#br2))
3. System informs a [Buyer](#ac2) who placed the highest bid before the end of an auction about winning the auction.
4. System informs a [Seller](#ac1) about who won the auction and what was the highest bid.

**Alternative scenarios:** 

1.A. No bids were placed during the auction. ([BR6](#br6))
* 1.A.1. System notifies [Seller](#ac1) that the auction ended without bids.
* 1.A.2. System returns the product to [Seller](#ac1)'s inventory.
* 1.A.3. End of use case.

---

<a id="uc4"></a>
### UC4: Transferring money to [Seller](#ac1)

**Actors:** [Seller](#ac1), [Buyer](#ac2)

**Main scenario:**
1. System checks the highest bid that has been made, and saves the money to be paid to [Seller](#ac1).
2. System informs a [Buyer](#ac2) about the amount due to the [Seller](#ac1).
3. [Buyer](#ac2) makes a payment to a [Seller](#ac1).
4. System verifies if the payment has been made.
5. System verifies if the amount of money paid is equal to the money saved in step 1. ([BR5](#br5))
6. System informs [Buyer](#ac2) about a successful payment.
7. System informs [Seller](#ac1) that a payment has been made.

**Alternative scenarios:** 

4.A. Payment is not received by the system.
* 4.A.1. System asks [Buyer](#ac2) to make the payment again.
* 4.A.2. Continue at step 2.

5.A. Amount of money paid is less than expected value. ([BR5](#br5))
* 5.A.1. System calculates the difference to be paid.
* 5.A.2. System updates the money to be paid to [Seller](#ac1).
* 5.A.3. Continue at step 2.

5.B. Amount of money paid is greater than expected value. ([BR5](#br5))
* 5.B.1. System returns the [Buyer](#ac2) the excessive amount of money.

---

<a id="uc5"></a>
### UC5: Transferring a product to [Buyer](#ac2)

**Actors:** [Seller](#ac1), [Buyer](#ac2)

**Main scenario:**
1. [Seller](#ac1) prepares an object to be delivered to [Buyer](#ac2).
2. [Seller](#ac1) hands out the object to the system.
3. System checks the validity of the object. ([BR4](#br4))
4. System asks [Buyer](#ac2) to take the object.
5. [Buyer](#ac2) takes the object.

**Alternative scenarios:** 

3.A. Received object is invalid.
* 3.A.1. System asks [Seller](#ac1) to take invalid object and deliver a right one.
* 3.A.2. Continue at step 1.

5.A. [Buyer](#ac2) does not take the object.
* 5.A.1. Return an object to [Seller](#ac1).

---

<a id="uc6"></a>
### UC6: Withdrawing a product from an auction 

**Actors:** [Seller](#ac1)

**Main scenario:**
1. [Seller](#ac1) reports to a system a willingness to withdraw a product from an auction.
2. System checks if no bid has been made on a product. ([BR3](#br3))
3. System ends an auction.
4. System asks [Seller](#ac1) to take the product.

**Alternative scenarios:** 

2.A. There is a bid made on the product.
* 2.A.1. System informs [Seller](#ac1) that removal is unavailable.
* 2.A.2. End of use case.

---

<a id="uc7"></a>
### UC7: Modifying a bid 

**Actors:** [Buyer](#ac2)

**Main scenario:**
1. [Buyer](#ac2) reports to the system a willingness to modify their bid.
2. System checks if an auction is active. ([BR3](#br3))
3. System checks if the new offer is greater than current highest bid. ([BR1](#br1))
4. System changes the current highest bid.

**Alternative scenarios:** 

2.A. Time of the auction elapsed.
* 2.A.1. End of use case.

3.A. The bid is not greater by at least 1.00 Euro than the current highest bid. ([BR1](#br1))
* 3.A.1. System informs about invalid entered bid.
* 3.A.2. End of use case.

---

<a id="uc8"></a>
### UC8: Withdraw a bid

**Actors:** [Buyer](#ac2)

**Main scenario:**
1. [Buyer](#ac2) reports to the system a willingness to withdraw their bid.
2. System checks if an auction is still active. ([BR3](#br3))
3. System checks if the [Buyer](#ac2)'s bid is the current highest bid.
4. System removes the bid from the auction.
5. System updates the current highest bid to the next highest bid if available.

**Alternative scenarios:** 

2.A. Time of the auction elapsed.
* 2.A.1. System informs [Buyer](#ac2) that bid withdrawal is no longer possible.
* 2.A.2. End of use case.

3.A. The bid is the current highest bid.
* 3.A.1. System informs [Buyer](#ac2) that the highest bid cannot be withdrawn.
* 3.A.2. End of use case.

---


## Business objects (also known as domain or IT objects)

### BO1: Auction

The auction is a form of concluding a sale and purchase transaction in which the Seller specifies the starting bid of the product, while the Buyers may offer their own purchase offer, each time proposing a bid higher than the currently offered bid. The auction ends after a specified period of time. If at least one purchase offer has been submitted, the product is purchased by the Buyer who offered the highest bid. 

### BO2: Product

A physical or digital item to be auctioned.

### BO3: Bid

A bid represents an offer made by a Buyer for a specific product at an auction. It contains the amount offered and a timestamp when the bid was placed.

### BO4: Payment

A payment represents the transfer of funds from the Buyer to the Seller after winning an auction. It includes the payment amount, payment method, and payment status.

## Business rules

<a id="br1"></a>
### BR1: Bidding at auction

Bidding at auction requires submitting an amount higher than current by a minimum of EUR 1.00

<a id="br2"></a>
### BR2: Winning an auction

Auction is won by [Buyer](#ac2) who submitted the highest bid before the end of the auction (time expires).

<a id="br3"></a>
### BR3: Auction Status

An auction is considered active from its creation time until the predefined end time elapses. Once a bid is placed, [Seller](#ac1) is not allowed to withdraw a product. After an auction duration elapses, bids cannot be placed.

<a id="br4"></a>
### BR4: Validating the product
The product delivered by the [Seller](#ac1) must match exactly the description provided when the auction was created.

<a id="br5"></a>
### BR5: Validating the payment
The system must verify that the payment received matches the winning bid amount. The system must handle partial payments and overpayments according to defined procedures.

<a id="br6"></a>
### BR6: Auctions Without Bids

If an auction ends with no bids placed, the product remains unsold and is returned to the Seller's inventory. The system must notify the [Seller](#ac1) that their auction has ended without successful bids.

<a id="br7"></a>
### BR7: Auction Duration

All auctions must have a predetermined length. The auction automatically closes when this time elapses. The duration of auction cannot be modified once the auction has started.

## CRUDL Matrix

| Use case                                  | Auction | Product | Bid   | Payment |
| ----------------------------------------- | ------- | ------- | ---   | ---     |
| UC1: Offering a product at an auction     |    C    | C       | ...   | ...     |
| UC2: Bidding on a product                 |   RU    | R       | C     | ...     |
| UC3: Receiving auction outcome notification | R     | RU      | R     | ...     |
| UC4: Transferring money to Seller         | R       | ...     | R     | CU      |
| UC5: Transferring a product to Buyer      | ...     | RU      | ...   | RU      |
| UC6: Withdrawing a product from auction   | RUD     | RUD     | ...   | ...     |
| UC7: Modifying a bid                       | RU      |  R      | RU    | ...     |
| UC8: Withdraw a bid                       | RU      |  R      | RUD   | ...     |
| UC9: Withdraw a payment                   | R       |  R      | R     | RUD     |
| UC10: List auction details                | RL      |  R      | RL    | ...     |
| UC11: List product details                | ...     |  RL     | ...   | ...     |
| UC12: List payment details                | R       |  ...    | R     | RL      |