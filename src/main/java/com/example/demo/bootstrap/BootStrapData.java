package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

       /*
        OutsourcedPart o= new OutsourcedPart();
        o.setCompanyName("Western Governors University");
        o.setName("out test");
        o.setInv(5);
        o.setPrice(20.0);
        o.setId(100L);
        outsourcedPartRepository.save(o);
        OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());
        */
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            System.out.println(part.getName()+" "+part.getCompanyName());
        }

        /*
        Product bicycle= new Product("bicycle",100.0,15);
        Product unicycle= new Product("unicycle",100.0,15);
        productRepository.save(bicycle);
        productRepository.save(unicycle);
        */

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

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
    }
}
