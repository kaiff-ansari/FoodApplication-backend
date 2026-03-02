package com.food.applicationBackend.service;

import com.food.applicationBackend.exception.APIException;
import com.food.applicationBackend.exception.ResourceNotFoundException;
import com.food.applicationBackend.models.Category;
import com.food.applicationBackend.models.Food;
import com.food.applicationBackend.payload.FoodDTO;
import com.food.applicationBackend.payload.FoodResponse;
import com.food.applicationBackend.repository.CategoryRepository;
import com.food.applicationBackend.repository.FoodRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private CategoryRepository categoryRepository;

   @Autowired
   private FileService fileService;

   @Autowired
   private ModelMapper modelMapper;

    @Value("${project.image}")
    private String path;
    @Override
    public FoodDTO addProduct(Long categoryId, FoodDTO foodDTO) {

       Category category = categoryRepository.findById(categoryId).orElseThrow(
                ()-> new ResourceNotFoundException("Category", "categoryId", categoryId));


        boolean isFoodNotPresent = true;
        List<Food> foods = category.getFoods();
        for (Food value : foods){

            if (value.getFoodName().equals(foodDTO.getFoodName())){
                isFoodNotPresent = false;
                break;
            }
        }


        if (isFoodNotPresent){

            Food food = modelMapper.map(foodDTO,Food.class);

            food.setFoodName(food.getFoodName());
            food.setDescription(food.getDescription());
            food.setImage(food.getImage());
            food.setPrice(food.getPrice());
            food.setCategory(category);
             Food savedFood = foodRepository.save(food);
             return modelMapper.map(savedFood, FoodDTO.class);
        }else {
            throw new APIException("Food is already exits ");
        }




    }

    @Override
    public FoodResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {

        Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber,pageSize,sortByAndOrder);
        Page<Food> foodPage = foodRepository.findAll(pageDetails);
        List<Food> foods = foodPage.getContent();


        if (foods.isEmpty()){
            throw new APIException(" No food till now");
        }

        List<FoodDTO> foodDTOS = foods.stream()
                .map(food -> modelMapper.map(food, FoodDTO.class))
                .toList();

        FoodResponse foodResponse = new FoodResponse();
        foodResponse.setContent(foodDTOS);
        foodResponse.setPageNumber(foodPage.getNumber());
        foodResponse.setPageSize(foodPage.getSize());
        foodResponse.setTotalElement(foodPage.getTotalElements());
        foodResponse.setTotalPages(foodPage.getTotalPages());
        foodResponse.setLastPage(foodPage.isLast());
        return foodResponse;

    }

    @Override
    public FoodResponse searchFoodByKeyword(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {

        Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber,pageSize,sortByAndOrder);
        Page<Food> foodPage = foodRepository.findByFoodNameLikeIgnoreCase('%' + keyword + '%',pageDetails);
        List<Food> foods = foodPage.getContent();

        if (foods.size() == 0){
            throw new APIException("Product not found with keyword: " + keyword);
        }

        List<FoodDTO> foodDTOS = foods.stream()
                .map(food -> modelMapper.map(food, FoodDTO.class))
                .toList();

        FoodResponse foodResponse = new FoodResponse();
        foodResponse.setContent(foodDTOS);
        foodResponse.setPageNumber(foodPage.getNumber());
        foodResponse.setPageSize(foodPage.getSize());
        foodResponse.setTotalElement(foodPage.getTotalElements());
        foodResponse.setTotalPages(foodPage.getTotalPages());
        foodResponse.setLastPage(foodPage.isLast());
        return foodResponse;
    }

    @Override
    public FoodResponse searchByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
        Category category = categoryRepository.findById(categoryId).
                orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId",categoryId));

        Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber,pageSize,sortByAndOrder);
        Page<Food> foodPage = foodRepository.findByCategoryOrderByPriceAsc(category,pageDetails);
        List<Food> foods = foodPage.getContent();

        if (foods.size() == 0){
            throw new APIException(category.getCategoryName() + " category does not have any products");
        }

        List<FoodDTO> foodDTOS = foods.stream()
                .map(food -> modelMapper.map(food, FoodDTO.class))
                .toList();

        FoodResponse foodResponse = new FoodResponse();
        foodResponse.setContent(foodDTOS);
        foodResponse.setPageNumber(foodPage.getNumber());
        foodResponse.setPageSize(foodPage.getSize());
        foodResponse.setTotalElement(foodPage.getTotalElements());
        foodResponse.setTotalPages(foodPage.getTotalPages());
        foodResponse.setLastPage(foodPage.isLast());
        return foodResponse;
    }

    @Override
    public FoodDTO deleteFood(Long foodId) {

      Food food =  foodRepository.findById(foodId).orElseThrow(
                ()-> new ResourceNotFoundException("Food", "foodId",foodId));

      foodRepository.delete(food);
      return modelMapper.map(food, FoodDTO.class);

    }

    @Override
    public FoodDTO updateFoodById(Long foodId, FoodDTO foodDTO) {

        Food foodFromDb =  foodRepository.findById(foodId).orElseThrow(
                ()-> new ResourceNotFoundException("Food", "foodId",foodId));



        Food food = modelMapper.map(foodDTO,Food.class);
        foodFromDb.setFoodName(food.getFoodName());
        foodFromDb.setDescription(food.getDescription());
        foodFromDb.setImage(food.getImage());
        foodFromDb.setPrice(food.getPrice());
        Food savedFood = foodRepository.save(foodFromDb);
        return modelMapper.map(savedFood, FoodDTO.class);



    }

    @Override
    public FoodDTO updateProductImage(Long foodId, MultipartFile image) throws IOException {

        Food food = foodRepository.findById(foodId).orElseThrow(
                ()-> new ResourceNotFoundException("Food", "foodId",foodId));

        String filename = fileService.uploadImage(path,image);
        food.setImage(filename);
       Food savedFood = foodRepository.save(food);
       return modelMapper.map(savedFood, FoodDTO.class);
    }

}
