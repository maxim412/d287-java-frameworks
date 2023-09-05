Note 1: 9/3/2023 8:14PM:

Prompt D: Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.

File Names: about.html, MainScreenControllerr.java
Line Numbers: about.html: 1-34, MainScreenControllerr.java: 97-98

Changes: 

In about.html:

Added an about.html page. Linked a stylesheet, added a navbar at the top linking the home and about page.

Added an about-section telling who the company (Velox's Computers ) is and what we do.

Added an about-section with the mission statement, with founded date and a description of the company.

Lastly, added an "Our Team" section with my name: Maxim Babadzhan, who I am in the company, my email, and what I do for the company.

In MainScreenControllerr.java:

Added mapping for /about that returns the about page.


Note 2: 9/3/2023 8:31PM:

Prompt C: Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.
Note: Do not remove any elements that were included in the screen. You may add any additional elements you would like or any images, colors, and styles, although it is not required.

File Name: mainscreen.html

Line Number: 38, 17-33, 14

Changes: changed the form action to /mainscreen, added a navigation bar at the top, with a logo linking to /mainscreen, and the two
navbar links pointing to /mainscreen and /about labeled 'Home' and 'About'.



Note 3: 9/3/2023 9:34PM:

Prompt E: Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.
Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory 
appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items 
are added, make a “multi-pack” part.

File Name: VeloxsDataInitializer.java

Line Number: 1-97

Changes: Added the two repos, created an initializer linking the repos.

Create a run method that clears the database

Create two HashMaps for product & part counts.

Created two String Arrays for product and part names.

Parsed through the productNames & partNames arrays and added the key of the productNames and partNames +1 to their respective HashMaps.

Create two sets, partSet and productSet as LinkedHashSets to store parts and products.

Parsed through Map.Entry<String, Integer> entry : partCounts.entrySet(), to get the part name and it's respective count.
Then checked if it's count is greater than 1, if so that means it's a duplicate, so it creates a multipack, adds it to the Set, and saves it
to the repo.

If it's not a multipack, save it to the set and the repo.

Parsed through Map.Entry<String, Integer> entry : productCounts.entrySet() and got the productName from the key, and the count, from the entry
value. Created a new product, saved it to the set, and saved it to the repository.

Lastly, created a list of the productSet, called sortedProducts, then sorted it with Comparator by ProductName, then parsed through it
and printed the name, price, and inventory by the product's getter methods.

Then, created a list of the partSet, called sortedParts, then sorted it with Comparator by PartName, then parsed through it
and printed the name, price, and inventory by the product's getter methods.



Note 4: 9/3/23 9:55PM.

Files: mainscreen.html, MainScreenControllerr.java, buyButtonSuccessMessage.html, buyButtonFailureMessage.html

Prompt

F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:

•   The “Buy Now” button must be next to the buttons that update and delete products.

•   The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.

•   Display a message that indicates the success or failure of a purchase.


Lines: mainscreen.html: 101-104, MainScreenController.java: 40- 83,  buyButtonFailureMessage.html 1-19,  buyButtonSuccesssMessage.html 1-19


Changes:


In mainscreen.html: 

Added a form field with th:action called '/buyProduct' that gets passed in th:value 'tempProduct.id' from the list of products.

Added a button type labeled 'Submit' called 'Buy Now'.


In MainScreenControllerr.java: from lines 40- 83: mapped /buyButtonSuccessMessage, /buyButtonFailureMessage, /, /buyProduct. 
Created their respective functions. 

For /buyButtonSuccessMessage, created a function called buyButtonSuccessMessage that returns buyButtonSuccessMessage. 

For /buyButtonFailureMessage, created a function called buyButtonFailureMessage that returns buyButtonFailureMessage.

For /buyProduct, created a function called /buyProduct that requests parameters "productId" from the mainscreen.html buyButton, and also
takes productId and model.

Creates a product from the productService with the same id as what the function argument takes ( productId). 

If this product isn't null, gets the inventory, and re-sets the inventory as inventory - 1, then saves the product.

Then, add the attribute with the success message, then redirects to buyButtonSuccessMessage.

If it can't find the product, adds a failure attribute message to the model and returns the buyButtonFailureMessage;

In buyButtonFailureMessage.html 1-19, labeled the title Failure Message, set a timeout of 2000 that afterwards redirects to mainscreen.
Created a h1 labeled Failure! And paragraph saying the purchase failed.

In buyButtonSuccesssMessage.html 1-19, labeled the title Success Message, set a timeout of 2000 that afterwards redirects to mainscreen.
Created a h1 labeled Success! And paragraph saying the purchase succeeded.



Note 5: 9/4/2023 3:47PM.


Prompt: G. Modify the parts to track maximum and minimum inventory by doing the following:

•   Add additional fields to the part entity for maximum and minimum inventory.

•   Modify the sample inventory to include the maximum and minimum fields.

•   Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.


File Names: Part.java, VeloxsDataInitalizer.java, partForm.html, InhousePartForm.html, OutsorcedPartForm.html
veloxscomputerdb.mv, application.properties


Lines: application.properties - line 6, Part.java 33-37, 47-53, 94-108 VeloxsDataInitalizer.java - 55, 59, partForm.html - 21 -25,
InhousePartForm.html - 24-28, OutsourcedPartForm.html - 24-28


Changes: 


application.properties: Changed db name (spring.datasource.url=) to veloxscomputerdb.mv. Also renamed the db file to veloxscomputerdb.mv.

InhousePartForm.html - Added input fields for max and min inventory. Labeled them respectively, and put an error field
for their respective name.

OutsourcedPartForm.html - Again, added input fields for max and min inventory. Labeled them respectively, and put an error field
for their respective name.

Part.java - Created variable max and min inventory. Updated the constructor to have arguments max and min inventory, updated with two
this. statements to set max and min inventory. Created getters and setters for max and min inventory.

VeloxsDataInitalizer.java - updated the part and multPackPart instance constructors to have min and max inventory fields.



Note 6: 6:29PM, 9/4/2023.


Prompt H. Add validation for between or at the maximum and minimum fields. The validation must include the following:

•   Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.

•   Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.

•   Display error messages when adding and updating parts if the inventory is greater than the maximum.


File Names: AddInousePartController.java, AddOutsourcedPartController.java, AddPartController.java, AddProductController.java, InhousePartForm.html,


Lines: AddInHousePartController.java 29-53, AddOutsourcedPartController.java 30-54, AddPartController.java 39-57, AddProductController.java
30-179, 6, 8, InhousePartForm.html 10, mainscreen.html 96-97, 106-107, OutsourcedPartForm.html 10, Product.java 34-52, 60-61, productForm.html 24-26,
VeloxsDataInitializer.java 69


Changes:


AddInHousePartController.java - changed function 'submitForm' to 'updateInHousePart' and mapping 'showFormAddInPart' to 'updateInHousePart' to not conflict with other
files.

In the updateInhousePart function, added a check to see if inhoused part's inventory is less than min inventory, if so, display a message that the 
inventory is below min inventory using bindingResult error.

Also added a check to see if inhoused part's inventory is greater than max inventory, if so, display a message that the
inventory is greater than max inventory using bindingResult error.


AddOutsourcedPartController.java - changed function 'submitForm' to 'updateOutsourcedPart' and mapping 'showFormAddOutPart' to 'updateOutsourcedPart' to not conflict with other
files.

In the updateOutsourcedPart function, added a check to to see if outsourced part's inventory is less than min inventory, if so, display a message that the
inventory is below min inventory using bindingResult error.

Also added a check to see if outsourced art's inventory is greater than max inventory, if so, display a message that the
inventory is greater than max inventory using bindingResult error.


AddPartController.java - 

In the updatePart function, added a check to see if  part's inventory is less than min inventory, if so, display a message that the
inventory is below min inventory using bindingResult error.

Also added a check to see if part's inventory is greater than max inventory, if so, display a message that the
inventory is greater than max inventory using bindingResult error.

Also added a check to see if binding result has errors, if so, return (redirect to ) part form. 


AddProductController.java -

Added imports for PartServiceImpl and ProductServiceImpl.

In the submitForm function, added a check to see if  product's inventory is less than min inventory, if so, display a message that the
inventory is below min inventory using bindingResult error, and return product form.

Also added a check to see if product's inventory is greater than max inventory, if so, display a message that the
inventory is greater than max inventory using bindingResult error and return product form.

Updated this to update with the new inventory from the submit form. Removed the lines creating a new product2 by the repo find id of 
product id, and removed setting product inv to product 2's inventory. Instead, just saved the original (and updated )product to repo.

Added a check to see if product's id is not 0, if so, creat a new product ( product 2) from the product service by the id of product.

Created a new partservice (partservice1) by context beans.

Created a new variable inventoryDifference which is the difference in inventory between product 1 and 2. Then set the inventory of product2 to product's inventory and saved product2 to the productService (repo).

If the inventory difference is greater than 0, parse the product2's parts and create a variable called partInventory which is equal to to the parsed part's inventory. Then set part's inventory to the partInventory - inventorydifference.

Then saved the parts to the part service.

Lastly, saved the product to the productService (repo) and returned the confirmationaddproduct page.

For function showProductFormForUpdate, created a repo using the context beans productservice.

For function deleteProduct, created a productService using context beans ProductService.impl

For function associatePart, edited the first else statement to add to product1's parts ( productservice's parts by id). Created a productService using context beans ProductService.impl. Saved to the partservice the part by the id.

For function removePart, edited the attribute adding to be of product instead of product1. Added functionality for the partservice removing product1's part by the id. Added a statement to add attributes to the model for product.

Also added a check to see if binding result has errors, if so, return (redirect to ) part form. 

At the end of the function, added a return ( redirect to ) mainscreen statement.


InhousePartForm.html 10:

Changed action mapping from showFormAddInPart to updateInhousePart.


mainscreen.html:

Added th fields to the thead for min and max inventory.

For the tr display of the products values, added a th text field for min and max inventory.


OutsourcedPartForm.html: 

Changed action mapping from showFormAddInPart to updateOutsourcedPart.


Product.java:

Added variables for max and min inventory, as well as getters and setters for max and min inventory.

In the Product constructor, added arguments for max and min inventory, and this. statements to declare them to max and min inventory.


productForm.html:

Added input text fields for min and max inventory.


VeloxsDataInitializer.java:

Edited the initialized Product instance to have min and max inventory fields.


Note 7, 12:53AM, 9/5/2023:

Prompt: I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.

Files: PartTest.Java

Lines: 104-138



Changes: 

Created test void function getMinInventory that creates a var minInventory and sets it to 1. Sets partIn minInventory to 
minInventory. AssertsEquals minInventory and partIn.getMinInventory to check if the two values are the same. Sets partOut minInventory 
to minInventory. AssertsEquals minInventory and partOut.getMinInventory to check if the two values are the same. 

Created test void function setMinInventory that creates a var minInventory and sets it to 1. Sets partIn minInventory to minInventory. 
AssertsEquals minInventory and partIn.getMinInventory to check if the two values are the same. Sets partOut minInventory to minInventory. 
AssertsEquals minInventory and partOut.getMinInventory to check if the two values are the same.

Created test void function getMaxInventory that creates a var maxInventory and sets it to 10. Sets partIn MaxInventory to MaxInventory.
AssertsEquals MaxInventory and partIn.getMaxInventory to check if the two values are the same. Sets partOut MaxInventory to MaxInventory. 
AssertsEquals MaxInventory and partOut.getMaxInventory to check if the two values are the same. 

Created test void function setMaxInventory that creates a var maxInventory and sets it to 10. Sets partIn MaxInventory to MaxInventory. 
AssertsEquals MaxInventory and partIn.getMaxInventory to check if the two values are the same. Sets partOut MaxInventory to MaxInventory. 
AssertsEquals MaxInventory and partOut.getMaxInventory to check if the two values are the same.