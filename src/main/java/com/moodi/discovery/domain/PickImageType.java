package com.moodi.discovery.domain;

import com.moodi.shared.error.BusinessException;
import com.moodi.shared.error.ErrorCode;

import java.util.Arrays;

/**
 * Pick 추천에 업로드할 수 있는 이미지 형식 (DSC-04).
 *
 * <p>OpenAI Vision API가 지원하는 형식(JPEG·PNG·GIF·WEBP)만 허용한다.
 * HEIC(iOS 기본 포맷)는 OpenAI가 지원하지 않아 클라이언트에서 JPEG로 변환 후 업로드해야 한다.
 */
public enum PickImageType {

    JPEG("image/jpeg", "jpg"),
    PNG("image/png", "png"),
    GIF("image/gif", "gif"),
    WEBP("image/webp", "webp");

    private final String contentType;
    private final String extension;

    PickImageType(String contentType, String extension) {
        this.contentType = contentType;
        this.extension = extension;
    }

    public static PickImageType from(String contentType) {
        if (contentType == null || contentType.isBlank()) {
            throw new BusinessException(ErrorCode.PICK_UNSUPPORTED_IMAGE_TYPE);
        }
        String normalized = contentType.trim().toLowerCase();
        return Arrays.stream(values())
                .filter(type -> type.contentType.equals(normalized))
                .findFirst()
                .orElseThrow(() -> new BusinessException(ErrorCode.PICK_UNSUPPORTED_IMAGE_TYPE));
    }

    public String getContentType() {
        return contentType;
    }

    public String getExtension() {
        return extension;
    }
}
