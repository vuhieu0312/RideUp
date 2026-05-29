package com.example.demo.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import lombok.AccessLevel;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RealtimeNotificationResponse {
    // Id thong bao duy nhat.
    String id;
    // Loai thong bao (PAYMENT_SUCCESS, TRIP_COMPLETED, ...).
    String type;
    // Tieu de thong bao.
    String title;
    // Noi dung thong bao.
    String message;
    // User nhan thong bao.
    String targetUserId;
    // Tham chieu nghiep vu (bookingId/tripId).
    String referenceId;
    // Thoi diem tao thong bao.
    LocalDateTime createdAt;
}
