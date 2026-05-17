Requirements:

- user should be able to insert coin
- user should get item if coin inserted
- if coins are more than required then he will get change else system will give refund
- user should not be able to perform operations other than what a particular vendingMachineState allows
- vending machine should allow to insert items
- there will be multiple shelves with items
- there will be multiple type of coins

Entities:

- Coin
- Product
- Inventory
- VendingMachine
- VendingMachineState
- IdleState
- SelectProductState
- HasCoinState
- DispenseState
- GetChangeState


ClassDesign:

1.Coin
Fields: integer value;
Methods: getValue();

2.Product
Fields: name, price;

3.Inventory
Fields: Map<Product, Integer> productCounts
Methods: addProduct(product, count), removeProduct(product), isAvailable(product)

4.VendingMachine
Fields: Inventory inventory, VendingMachineState idleState, selectProductState, InsertCoinState, DispenseState, getChangeState,
Product selectedProduct, integer totalPayment
Methods: addProduct(name, price, count), selectProduct(product), insertCoin(List<coin> coins), dispenseProduct(product), getChange()
setState(vendingMachineState), getInstance

5.VendingMachineState
Methods: addProduct(product, count), selectProduct(product), insertCoin(List<Coin>coin), dispenseProduct(), getChange()

6.IdleState, SelectProductState, HasCoinState, DispenseState, GetChangeState
Implements VendingMachineState