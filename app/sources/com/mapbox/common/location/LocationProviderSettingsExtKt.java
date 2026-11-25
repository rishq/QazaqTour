package com.mapbox.common.location;

import android.location.Criteria;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.location.LocationRequest;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import defpackage.cn1;
import defpackage.d8j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0004\u001a\u00020\u0005*\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0005H\u0000\u001a\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007*\u0004\u0018\u00010\u0002H\u0000\u001a\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u0007*\u0004\u0018\u00010\u0002H\u0000¨\u0006\f"}, d2 = {"minimumDisplacement", "", "Lcom/mapbox/common/location/LocationProviderRequest;", "default", "minimumInterval", "", "toCriteria", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/common/location/LocationError;", "Landroid/location/Criteria;", "toLocationRequest", "Lcom/google/android/gms/location/LocationRequest;", "common_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class LocationProviderSettingsExtKt {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AccuracyLevel.values().length];
            try {
                iArr[AccuracyLevel.HIGHEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccuracyLevel.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccuracyLevel.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AccuracyLevel.LOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AccuracyLevel.PASSIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final float minimumDisplacement(LocationProviderRequest locationProviderRequest, float f) {
        Float displacement = locationProviderRequest != null ? locationProviderRequest.getDisplacement() : null;
        return displacement == null ? f : displacement.floatValue();
    }

    public static /* synthetic */ float minimumDisplacement$default(LocationProviderRequest locationProviderRequest, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return minimumDisplacement(locationProviderRequest, f);
    }

    public static final long minimumInterval(LocationProviderRequest locationProviderRequest, long j) {
        IntervalSettings interval;
        Long minimumInterval = (locationProviderRequest == null || (interval = locationProviderRequest.getInterval()) == null) ? null : interval.getMinimumInterval();
        return minimumInterval == null ? j : minimumInterval.longValue();
    }

    public static /* synthetic */ long minimumInterval$default(LocationProviderRequest locationProviderRequest, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1000;
        }
        return minimumInterval(locationProviderRequest, j);
    }

    public static final Expected<LocationError, Criteria> toCriteria(LocationProviderRequest locationProviderRequest) {
        Criteria criteria = new Criteria();
        if (locationProviderRequest != null) {
            locationProviderRequest.getAccuracy();
            AccuracyLevel accuracy = locationProviderRequest.getAccuracy();
            int i = accuracy == null ? -1 : WhenMappings.$EnumSwitchMapping$0[accuracy.ordinal()];
            if (i == 1) {
                criteria.setCostAllowed(true);
                criteria.setPowerRequirement(3);
                criteria.setHorizontalAccuracy(3);
                criteria.setVerticalAccuracy(3);
                criteria.setBearingAccuracy(3);
                criteria.setSpeedAccuracy(3);
            } else if (i == 2) {
                criteria.setPowerRequirement(3);
                criteria.setHorizontalAccuracy(3);
                criteria.setVerticalAccuracy(3);
                criteria.setBearingAccuracy(3);
                criteria.setSpeedAccuracy(3);
            } else if (i == 3) {
                criteria.setPowerRequirement(2);
                criteria.setHorizontalAccuracy(2);
                criteria.setVerticalAccuracy(2);
                criteria.setBearingAccuracy(2);
                criteria.setSpeedAccuracy(2);
            } else if (i == 4) {
                criteria.setPowerRequirement(1);
                criteria.setHorizontalAccuracy(1);
                criteria.setVerticalAccuracy(1);
                criteria.setBearingAccuracy(1);
                criteria.setSpeedAccuracy(1);
            } else if (i != 5) {
                Expected<LocationError, Criteria> expectedCreateError = ExpectedFactory.createError(new LocationError(LocationErrorCode.INVALID_ARGUMENT, "Unsupported AccuracyLevel value: " + locationProviderRequest.getAccuracy()));
                expectedCreateError.getClass();
                return expectedCreateError;
            }
        }
        Expected<LocationError, Criteria> expectedCreateValue = ExpectedFactory.createValue(criteria);
        expectedCreateValue.getClass();
        return expectedCreateValue;
    }

    public static final Expected<LocationError, LocationRequest> toLocationRequest(LocationProviderRequest locationProviderRequest) {
        Long maximumInterval;
        Long minimumInterval;
        Long interval;
        LocationRequest locationRequestZ = LocationRequest.Z();
        AccuracyLevel accuracy = locationProviderRequest != null ? locationProviderRequest.getAccuracy() : null;
        int i = accuracy == null ? -1 : WhenMappings.$EnumSwitchMapping$0[accuracy.ordinal()];
        int i2 = 100;
        if (i != 1 && i != 2) {
            if (i == 3) {
                i2 = 102;
            } else if (i == 4) {
                i2 = SyslogConstants.LOG_AUDIT;
            } else {
                if (i != 5) {
                    LocationErrorCode locationErrorCode = LocationErrorCode.INVALID_ARGUMENT;
                    StringBuilder sb = new StringBuilder("Unsupported AccuracyLevel value: ");
                    sb.append(locationProviderRequest != null ? locationProviderRequest.getAccuracy() : null);
                    Expected<LocationError, LocationRequest> expectedCreateError = ExpectedFactory.createError(new LocationError(locationErrorCode, sb.toString()));
                    expectedCreateError.getClass();
                    return expectedCreateError;
                }
                i2 = 105;
            }
        }
        d8j.X(i2);
        locationRequestZ.b = i2;
        IntervalSettings interval2 = locationProviderRequest.getInterval();
        if (interval2 != null && (interval = interval2.getInterval()) != null) {
            long jLongValue = interval.longValue();
            cn1.o("intervalMillis must be greater than or equal to 0", jLongValue >= 0);
            long j = locationRequestZ.d;
            long j2 = locationRequestZ.c;
            if (j == j2 / 6) {
                locationRequestZ.d = jLongValue / 6;
            }
            if (locationRequestZ.j == j2) {
                locationRequestZ.j = jLongValue;
            }
            locationRequestZ.c = jLongValue;
        }
        IntervalSettings interval3 = locationProviderRequest.getInterval();
        if (interval3 != null && (minimumInterval = interval3.getMinimumInterval()) != null) {
            long jLongValue2 = minimumInterval.longValue();
            cn1.q(jLongValue2 >= 0, "illegal fastest interval: %d", minimumInterval);
            locationRequestZ.d = jLongValue2;
        }
        IntervalSettings interval4 = locationProviderRequest.getInterval();
        if (interval4 != null && (maximumInterval = interval4.getMaximumInterval()) != null) {
            long jLongValue3 = maximumInterval.longValue();
            cn1.q(jLongValue3 >= 0, "illegal max wait time: %d", maximumInterval);
            locationRequestZ.e = jLongValue3;
        }
        Float displacement = locationProviderRequest.getDisplacement();
        if (displacement != null) {
            float fFloatValue = displacement.floatValue();
            if (fFloatValue < 0.0f) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(fFloatValue).length() + 22);
                sb2.append("invalid displacement: ");
                sb2.append(fFloatValue);
                throw new IllegalArgumentException(sb2.toString());
            }
            locationRequestZ.h = fFloatValue;
        }
        Expected<LocationError, LocationRequest> expectedCreateValue = ExpectedFactory.createValue(locationRequestZ);
        expectedCreateValue.getClass();
        return expectedCreateValue;
    }
}
