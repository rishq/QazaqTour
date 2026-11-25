package io.ktor.server.util;

import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.InternalAPI;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0004*\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\" \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Ljava/time/Instant;", "Lio/ktor/util/date/GMTDate;", "toGMTDate", "(Ljava/time/Instant;)Lio/ktor/util/date/GMTDate;", "Ljava/time/ZonedDateTime;", "(Ljava/time/ZonedDateTime;)Lio/ktor/util/date/GMTDate;", "Ljava/util/Date;", "Ljava/time/LocalDateTime;", "toLocalDateTime", "(Ljava/util/Date;)Ljava/time/LocalDateTime;", "toZonedDateTime", "(Ljava/util/Date;)Ljava/time/ZonedDateTime;", "Ljava/time/ZoneId;", "GreenwichMeanTime", "Ljava/time/ZoneId;", "getGreenwichMeanTime", "()Ljava/time/ZoneId;", "getGreenwichMeanTime$annotations", "()V", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DateUtilsJvmKt {
    private static final ZoneId GreenwichMeanTime;

    static {
        ZoneId zoneIdOf = ZoneId.of("GMT");
        zoneIdOf.getClass();
        GreenwichMeanTime = zoneIdOf;
    }

    public static final ZoneId getGreenwichMeanTime() {
        return GreenwichMeanTime;
    }

    public static final GMTDate toGMTDate(Instant instant) {
        instant.getClass();
        return DateJvmKt.GMTDate(Long.valueOf(TimeUnit.SECONDS.toMillis(instant.atZone(ZoneOffset.UTC).toEpochSecond())));
    }

    @InternalAPI
    public static final LocalDateTime toLocalDateTime(Date date) {
        date.getClass();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
        localDateTimeOfInstant.getClass();
        return localDateTimeOfInstant;
    }

    @InternalAPI
    public static final ZonedDateTime toZonedDateTime(Date date) {
        date.getClass();
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(date.toInstant(), GreenwichMeanTime);
        zonedDateTimeOfInstant.getClass();
        return zonedDateTimeOfInstant;
    }

    @InternalAPI
    public static /* synthetic */ void getGreenwichMeanTime$annotations() {
    }

    public static final GMTDate toGMTDate(ZonedDateTime zonedDateTime) {
        zonedDateTime.getClass();
        Instant instant = zonedDateTime.toInstant();
        instant.getClass();
        return toGMTDate(instant);
    }
}
