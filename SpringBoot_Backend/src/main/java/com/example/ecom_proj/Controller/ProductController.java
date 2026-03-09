package com.example.ecom_proj.Controller;

import java.io.IOException;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.ecom_proj.Model.Product;
import com.example.ecom_proj.Service.ProductService;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {
    
    @Autowired
    private ProductService service;

     @GetMapping("/products")
     public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(service.getAllProducts(),HttpStatus.OK);

     }

     @GetMapping("/product/{id}")
     public ResponseEntity<Product> getProductByID(@PathVariable int id){
      Product product = service.getProductByID(id);

      if(product!=null){
      return new ResponseEntity<>(product,HttpStatus.OK);}
      else{
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
      }
     }

     @PostMapping("/product")
     public ResponseEntity<?> addProduct(@RequestPart Product product,@RequestPart MultipartFile imageFile){
      try {
         System.out.println(product);
        Product p1 = service.addProduct(product,imageFile);
        return new ResponseEntity<>(p1,HttpStatus.CREATED);
      } catch (Exception e) {
         return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
      }
     }

     @GetMapping("/product/{productID}/image")
     public ResponseEntity<byte[]> getImagesBYProductID(@PathVariable int productID){
      
         Product p2 = service.getProductByID(productID);
         byte[] imageFile = p2.getImageData();
         return ResponseEntity.ok().contentType(MediaType.valueOf(p2.getImageType())).body(imageFile);

     }
     
     @PutMapping("/product/{id}")
     public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestPart Product product,@RequestPart MultipartFile imageFile){
        Product p3 = null;
        try {
         p3 = service.updateProduct(id,product,imageFile);
        } catch (IOException e) {
         // TODO Auto-generated catch block
         e.printStackTrace();
        }
        if(p3!=null)
         return new ResponseEntity<>("Updated",HttpStatus.OK);
        
        else
         return new ResponseEntity<>("Not updated",HttpStatus.BAD_REQUEST);
     }

     @DeleteMapping("/product/{id}")
     public ResponseEntity<String> deleteProduct(@PathVariable int id){
          Product p = service.getProductByID(id);

          if(p!=null){
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
          }else{
            return new ResponseEntity<>("Not found",HttpStatus.NOT_FOUND);
          }
     }

     @GetMapping("/products/search")
     public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
            System.out.println("Searching with : "+ keyword);
            List<Product> products = service.searchProduct(keyword);
            return new ResponseEntity<>(products,HttpStatus.OK);


     }
   
}

