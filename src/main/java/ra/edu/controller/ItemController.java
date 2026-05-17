package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Item;
import ra.edu.service.ItemService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/items")
@RequiredArgsConstructor
public class ItemController {
    private final ItemService itemService;
    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Item>>> findAll() {
        try {
            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            true,
                            "Lấy danh sách item thành công!",
                            itemService.findAll(),
                            HttpStatus.OK
                    ),
                    HttpStatus.OK
            );

        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            false,
                            e.getMessage(),
                            null,
                            HttpStatus.INTERNAL_SERVER_ERROR
                    ),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<?>> findById(
            @PathVariable Long id
    ) {

        try {

            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            true,
                            "Lấy item thành công!",
                            itemService.findById(id),
                            HttpStatus.OK
                    ),
                    HttpStatus.OK
            );

        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            false,
                            "Item không tồn tại!",
                            null,
                            HttpStatus.NOT_FOUND
                    ),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<?>> save(
            @RequestBody Item item
    ) {

        try {

            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            true,
                            "Tạo item thành công!",
                            itemService.save(item),
                            HttpStatus.CREATED
                    ),
                    HttpStatus.CREATED
            );

        } catch (Exception e) {

            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            false,
                            e.getMessage(),
                            null,
                            HttpStatus.BAD_REQUEST
                    ),
                    HttpStatus.BAD_REQUEST
            );
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<?>> update(
            @PathVariable Long id,
            @RequestBody Item item
    ) {

        try {

            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            true,
                            "Cập nhật item thành công!",
                            itemService.update(id, item),
                            HttpStatus.OK
                    ),
                    HttpStatus.OK
            );

        } catch (Exception e) {

            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            false,
                            "Item không tồn tại!",
                            null,
                            HttpStatus.NOT_FOUND
                    ),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<?>> delete(
            @PathVariable Long id
    ) {

        try {

            itemService.delete(id);

            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            true,
                            "Xóa item thành công!",
                            null,
                            HttpStatus.NO_CONTENT
                    ),
                    HttpStatus.NO_CONTENT
            );

        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ApiDataResponse<>(
                            false,
                            "Item không tồn tại!",
                            null,
                            HttpStatus.NOT_FOUND
                    ),
                    HttpStatus.NOT_FOUND
            );
        }
    }
}