# Western Governors University
# D287 Java Frameworks
## Zoey Hankins

**A.  Create your subgroup and project by logging into GitLab using the web link provided and using the “GitLab How-To” web link, and do the following:**

•  Clone the project to the IDE.

•  Commit with a message and push when you complete each of the tasks listed below (e.g., parts C to J).

`**DONE**`

_Note: You may commit and push whenever you want to back up your changes, even if a task is not complete._


•  Submit a copy of the Git repository URL and a copy of the repository branch history retrieved from your repository, which must include the commit messages and dates.


_Note: Wait until you have completed all the following prompts before you create your copy of the repository branch history._


**B.  Create a README file that includes notes describing where in the code to find the changes you made for each of parts C to J. Each note should include the prompt, file name, line number, and change.**

`**DONE**`

**C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.**

        Changes to mainscreen.html

        Line 14    <title>Mechanical Keyboard Shop</title>
        Line 19    <h1>Zoeys Mechanical Keyboard Shop</h1>

_Note: Do not remove any elements that were included in the screen. You may add any additional elements you would like or any images, colors, and styles, although it is not required._


**D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.**

        1. Creating new page 'about.html'

            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <title>About</title>
            </head>
            <body>
            <h1>About Zoeys Mechanical Shop</h1>
            <p>This shop is dedicated to bringing you mechanical keyboards that fit all of your needs!</p>

            <a th:href="@{/mainscreen}">Main Screen</a>
            </body>
            </html>

        2. Changes to 'mainscreen.html'

            *Line 21 

            <!-- about page  -->
            <a th:href="@{about}">About</a>

        3. Insert into 'MainScreenControllerr.java'

            *Line 56-60

            // about.html page
            @RequestMapping("/about")
            public String about() {
                return "about";
            }


**E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.**

_Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part._

        1. Inserting into `BootStrapData.java`
        
            *Lines 77-122
    
            if(partRepository.count()==0){
                InhousePart printCircuitBoard=new InhousePart();
                printCircuitBoard.setName("Print Circuit Board");
                printCircuitBoard.setPrice(14.99);
                printCircuitBoard.setInv(10);
                printCircuitBoard.setMinimum(0);
                printCircuitBoard.setMaximum(100);
    
                InhousePart keys=new InhousePart();
                keys.setName("Key Caps");
                keys.setPrice(19.99);
                keys.setInv(10);
                keys.setMinimum(0);
                keys.setMaximum(100);
    
                InhousePart keySwitch=new InhousePart();
                keySwitch.setName("Key Switches");
                keySwitch.setPrice(19.99);
                keySwitch.setInv(10);
                keySwitch.setMinimum(0);
                keySwitch.setMaximum(100);
    
                InhousePart softwareCable=new InhousePart();
                softwareCable.setName("Keyboard Cable");
                softwareCable.setPrice(34.99);
                softwareCable.setInv(10);
                softwareCable.setMinimum(0);
                softwareCable.setMaximum(100);
    
                InhousePart frame=new InhousePart();
                frame.setName("Keyboard Frame");
                frame.setPrice(39.99);
                frame.setInv(10);
                frame.setMinimum(0);
                frame.setMaximum(100);
    
                partRepository.save(printCircuitBoard);
                partRepository.save(keys);
                partRepository.save(keySwitch);
                partRepository.save(softwareCable);
                partRepository.save(frame);
            }
    
            if(productRepository.count()==0) {
                Product keyboard1=new Product("Regular Mechanical Keyboard", 99.99, 20);
                Product keyboard2=new Product("All Pink Keyboard", 199.99, 20);
                Product keyboard3=new Product("Red Wings Themed Keyboard", 299.99, 20);
                Product keyboard4=new Product("Advanced Keyboard", 399.99, 20);
                Product keyboard5=new Product("Extremely Advanced Bluetooth Smart Keyboard", 499.99, 20);
    
                productRepository.save(keyboard1);
                productRepository.save(keyboard2);
                productRepository.save(keyboard3);
                productRepository.save(keyboard4);
                productRepository.save(keyboard5);
            }

**F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:**
* The “Buy Now” button must be next to the buttons that update and delete products.
* The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
* Display a message that indicates the success or failure of a purchase.


        1. `Create purchaseconfirmation.html`
            
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <title>Purchase Confirmation</title>
            </head>
            <body>
            <h1>Your product has been successfully purchased</h1>
        
            <a th:href="@{/mainscreen}">Main Screen</a>
            </body>
            </html>
        
    
        2. Create `purchaseerror.hmtl`
    
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <title>Purchase Error</title>
            </head>
            <body>
            <h1>There was an error in your purchase! Check the inventory stock.</h1>
            
            <a th:href="@{/mainscreen}">Main Screen</a>
            </body>
            </html>
        
    
        3. Changes to `mainscreen.hmtl`
        
            *Lines 88-89
        
            <a th:href="@{/buyproduct(productID=${tempProduct.id})}" class="btn btn-primary btn-sm mb-3"
            onclick="if(!(confirm('Are you sure you want to purchase this product?')))return false">Buy</a>
        
        
        4. Changes to `product.java`
    
            *Lines 107-115
        
            public boolean buyProduct() {
                if (this.inv >= 1 ) {
                    this.inv--;
                    return true;
                } else {
                    return false;
                }
            }
    
    
        5. Insert into `AddProductController.java`
        
            *Lines 176-188
        
            @GetMapping("/buyproduct")
            public String buyProduct(@RequestParam("productID") int theId, Model theModel ) {
                ProductService productService = context.getBean(ProductServiceImpl.class);
                Product product2 = productService.findById(theId);
                boolean purchaseConfirmation = product2.buyProduct();
        
                if (purchaseConfirmation) {
                    productService.save(product2);
                    return "purchaseconfirmation";
                }
                    return "purchaseerror";
                }

**G.  Modify the parts to track maximum and minimum inventory by doing the following:**
* Add additional fields to the part entity for maximum and minimum inventory.
        
        1. Changes to 'mainscreen.html'
        
            *Lines 42 & 43

            <th>Maximum</th>
            <th>Minimum</th>

            *Lines 55 & 56

            <td th:text="${tempPart.maximum}">1</td>
            <td th:text="${tempPart.minimum}">1</td>

  * Modify the sample inventory to include the maximum and minimum fields.

        2. Changes to `Part.java`
    
            *Lines 40-42

                @Min(value = 0, message = "Minimum inventory value must be positive")
                int minInv;
            
                @Min(value = 0, message = "Maximum inventory must be positive")
                @Max(value = 100, message = "Maximum inventory value must fall within set maximum")
                int maxInv;

            *Lines 57 & 58

              this.minimum = 0;
              this.maximum = 0;
        
            *Lines 101-105

                public void setMinimum(int minimum) { this.minimum = minimum; }
                public int getMinimum() { return minimum; }
            
                public void setMaximum(int maximum) { this.maximum = maximum; }
                public int getMaximum() { return maximum; }

        3. Insert into `InhousePart.java` & `OutsourcedPart.java`
            
            *Lines 18 & 19

            this.maximum = 100;
            this.minimum = 0;

        4. Insert into `BootStrapData.java`
            
            I added this to every part in the part repository.
            
            [*].setMinimum(0);
            [*].setMaximum(100);

* Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.

        4. Insert into `InhousePartForm.html`
        
        *Lines 24-28 for `Inhouse` & Lines 25-30 for `Outsourced`

        <p><input type="text" th:field="*{minimum}" placeholder="Minimum" class="form-control mb-4 col-4"/></p>
        <p th:if="${#fields.hasErrors('minimum')}" th:errors="*{minimum}">Inventory Error</p>
                
        <p><input type="text" th:field="*{maximum}" placeholder="Maximum" class="form-control mb-4 col-4"/></p>
        <p th:if="${#fields.hasErrors('maximum')}" th:errors="*{maximum}">Inventory Error</p>

* Rename the file the persistent storage is saved to.

        5. Changes to `application.properties`

        *Line 6

        From
          spring.datasource.url=jdbc:h2:file:~/spring-boot-h2-db102
        To
          spring.datasource.url=jdbc:h2:file:~/src/main/resources/spring-boot-h2-db102

* Modify the code to enforce that the inventory is between or at the minimum and maximum value.

      1. Insert into `Part.java`

      *Lines 128-135

          public void validateLimits() {
              if (this.inv < this.minimum) {
                  throw new RuntimeException("This value falls below required minimum.");
              }
              else if (this.inv > this.maximum) {
                  throw new RuntimeException("This value exceeds the allowed maximum.");
              }
          }

      2. Insert into `InHousePartServiceImpl.java`, `OutsourcedPartServiceImpl.java` & `PartServiceImpl.java`

          @Override
          public void save(* thePart) {
              thePart.validateLimits();
              partRepository.save(thePart);
          }

**H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:**
* Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
* Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.

        1. Create `MinimumValidator.java`
 
        package com.example.demo.validators;

        import com.example.demo.domain.Part;
        import org.springframework.beans.factory.annotation.Autowired;
        import org.springframework.context.ApplicationContext;
        
        import javax.validation.ConstraintValidator;
        import javax.validation.ConstraintValidatorContext;
        
        public class MinimumValidator implements ConstraintValidator <ValidMinimum, Part > {
            @Autowired
            private ApplicationContext context;
            public static  ApplicationContext myContext;
        
            @Override
            public void initialize(ValidMinimum constraintAnnotation) {
                ConstraintValidator.super.initialize(constraintAnnotation);
            }
        
            @Override
            public boolean isValid(Part part, ConstraintValidatorContext constraintValidatorContext) {
                return part.getInv() > part.getMinimum();
            }
        }


        2. Create `ValidMinimum.java`

            package com.example.demo.validators;
            
            import javax.validation.Constraint;
            import javax.validation.Payload;
            import java.lang.annotation.ElementType;
            import java.lang.annotation.Retention;
            import java.lang.annotation.RetentionPolicy;
            import java.lang.annotation.Target;
            
            @Constraint(validatedBy = {MinimumValidator.class})
            @Target({ElementType.TYPE})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface ValidMinimum {
                String message() default "Inventory cannot be lower than required minimum";
                Class<?> [] groups() default {};
                Class<? extends Payload> [] payload() default {};
            }


        3. applying minimum validator to `Part.java`
        
            *Line 4
    
            @ValidMinimum


        4. Modify `EnoufPartsValidator.java` to add validation logic.

            *Lines 36 - 44

              @Override
              public boolean isValid(Product product, ConstraintValidatorContext constraintValidatorContext) {
                  if (context == null) return true;
                  if (context != null) myContext = context;
                  ProductService repo = myContext.getBean(ProductServiceImpl.class);
                  if (product.getId() != 0) {
                      Product myProduct = repo.findById((int) product.getId());
                      for (Part p : myProduct.getParts()) {
                          if (p.getInv() < (product.getInv() - myProduct.getInv())) {
                              constraintValidatorContext.disableDefaultConstraintViolation();
                              constraintValidatorContext.buildConstraintViolationWithTemplate("Insufficient inventory for part: " + p.getName()).addConstraintViolation();
                              return false;
                              }
                          }
                          return true;
                      }
                      return false;
                  }
              }

        5. Insert into `Part.java` to apply validator classes

          *Line 5
              import com.example.demo.validators.ValidEnufParts;
            
          *Line 26
              @ValidEnufParts

* Display error messages when adding and updating parts if the inventory is greater than the maximum.

        1. Create `MaximumValidator.java`
                    
        package com.example.demo.validators;
                    
        import com.example.demo.domain.Part;
        import org.springframework.beans.factory.annotation.Autowired;
        import org.springframework.context.ApplicationContext;
                    
        import javax.validation.ConstraintValidator;
        import javax.validation.ConstraintValidatorContext;
            
            
        public class MaximumValidator implements ConstraintValidator<ValidMaximum, Part> {
            @Autowired
            private ApplicationContext context;
            public static ApplicationContext myContext;
                
            @Override
            public void initialize(ValidMaximum constraintAnnotation) {
                ConstraintValidator.super.initialize(constraintAnnotation);
            }
            
            @Override
            public boolean isValid(Part part, ConstraintValidatorContext constraintValidatorContext) {
                return part.getInv() <= part.getMaximum();
            }
          }



        2.  Create `ValidMaximum.java`

        package com.example.demo.validators;
        
        import com.example.demo.validators.MaximumValidator;
        
        import javax.validation.Constraint;
        import javax.validation.Payload;
        import java.lang.annotation.ElementType;
        import java.lang.annotation.Retention;
        import java.lang.annotation.RetentionPolicy;
        import java.lang.annotation.Target;
        
        @Constraint(validatedBy = {MaximumValidator.class})
        @Target({ElementType.TYPE})
        @Retention(RetentionPolicy.RUNTIME)
        public @interface ValidMaximum {
            String message() default "Inventory cannot exceed maximum value";
            Class<?> [] groups() default {};
            Class<? extends Payload> [] payload() default {};
        }

        3. applying maximum validator to `Part.java`
        
        *Line 4
            import.com.example.demo.validators.ValidMaximum;

        *Line 28
            @ValidMaximum

        
        4. Modify to ensure error messages will display on part and product forms

        *Lines 32-36 `InhousePartForm.html`

        <div th:if="${#fields.hasErrors()}">
            <ul>
                <li th:each="err : ${#fields.allErrors()}" th:text="${err}" class="error"/>
            </ul>
        </div>

        
        *Lines 33-37 `OutsourcedPartForm.html`

        <div th:if="${#fields.hasErrors()}">
            <ul>
                <li th:each="err : ${#fields.allErrors()}" th:text="${err}" class="error"/>
            </ul>
        </div>

**I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.**

        1. Insert into `PartTest.java`

        *Lines 159-176

        @Test
        void getMinimum() {
            int minimum=5;
            partIn.setMinimum(minimum);
            assertEquals(minimum, partIn.getMinimum());
            partOut.setMinimum(minimum);
            assertEquals(minimum, partOut.getMinimum());
        }
    
        @Test
        void getMaximum() {
            int maximum=5;
            partIn.setMaximum(maximum);
            assertEquals(maximum, partIn.getMaximum());
            partOut.setMaximum(maximum);
            assertEquals(maximum, partOut.getMaximum());
        }

**J.  Remove the class files for any unused validators in order to clean your code.**

        1. Deleted only `DeletePartValidator` as it was not being used.

**K.  Demonstrate professional communication in the content and presentation of your submission.**