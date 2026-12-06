package org.uestc.weglas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.uestc.weglas.base.dal.entity.EquipmentEntity;
import org.uestc.weglas.base.dal.mapper.EquipmentMapper;
import org.uestc.weglas.base.util.BaseResult;
import org.uestc.weglas.base.util.exception.AssertUtil;
import org.uestc.weglas.controller.support.ControllerBizRunner;
import org.uestc.weglas.core.service.AliyunOssService;
import org.uestc.weglas.core.util.UserContextHolder;
import org.uestc.weglas.biz.dto.EquipmentImageUploadDTO;

import java.util.Date;

@RestController
public class EquipmentImageController {

    @Autowired
    private EquipmentMapper equipmentMapper;

    @Autowired
    private AliyunOssService aliyunOssService;

    @PostMapping("/equipment/by-code/{assetCode}/image.json")
    public BaseResult<EquipmentImageUploadDTO> upload(@PathVariable("assetCode") String assetCode,
                                                       @RequestParam("file") MultipartFile file) {
        return ControllerBizRunner.run(result -> {
            AssertUtil.isTrue(UserContextHolder.isStaff(), "仅管理员可更改设备图片");
            EquipmentEntity equipment = equipmentMapper.selectByAssetCode(assetCode.trim());
            AssertUtil.notNull(equipment, "未找到该设备");
            AssertUtil.isTrue("ENABLED".equals(equipment.getStatus()), "设备已删除");
            String imageUrl = aliyunOssService.uploadEquipmentImage(equipment.getAssetCode(), file);
            equipment.setImageUrl(imageUrl);
            equipment.setUpdatedAt(new Date());
            equipmentMapper.updateById(equipment);
            result.setData(new EquipmentImageUploadDTO(imageUrl));
        });
    }
}
