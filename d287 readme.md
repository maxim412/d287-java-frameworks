Note 1: 9/3/2023 8:14PM:
Prompt D: Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.
File Name: about.html, MainScreenControllerr.java
Line Number: about.html: 1-34, MainScreenControllerr.java: 97-98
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



Note 4: 9/3/23 9:55PM

File: mainscreen.html, MainScreenControllerr.java, buyButtonSuccessMessage.html, buyButtonFailureMessage.html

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

buyButtonSuccesssMessage.html 1-19, labeled the title Success Message, set a timeout of 2000 that afterwards redirects to mainscreen.
Created a h1 labeled Success! And paragraph saying the purchase succeeded..