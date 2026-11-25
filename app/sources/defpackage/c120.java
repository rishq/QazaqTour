package defpackage;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c120 {
    public static final a Companion = new a(null);

    public static final String fromListItemType(r020.b bVar) {
        return Companion.fromListItemType(bVar);
    }

    public static final Instant instantFromIsoDateTimeString(String str) {
        return Companion.instantFromIsoDateTimeString(str);
    }

    public static final String instantToIsoDateTimeString(Instant instant) {
        return Companion.instantToIsoDateTimeString(instant);
    }

    public static final r020.b toListItemType(String str) {
        return Companion.toListItemType(str);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String fromListItemType(r020.b bVar) {
            bVar.getClass();
            return bVar.getSerializedName();
        }

        public final Instant instantFromIsoDateTimeString(String str) {
            if (str == null) {
                return null;
            }
            try {
                return (Instant) DateTimeFormatter.ISO_DATE_TIME.parse(str, new vty((byte) 2));
            } catch (DateTimeParseException e) {
                y.b("TimeUtil", "Error parsing date/time ".concat(str), e);
                return null;
            }
        }

        public final String instantToIsoDateTimeString(Instant instant) {
            if (instant != null) {
                return instant.toString();
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001e  */
        /* JADX WARN: Code duplicated, block: B:12:0x0021 A[RETURN] */
        public final r020.b toListItemType(String str) {
            str.getClass();
            for (r020.b bVar : r020.b.values()) {
                if (Intrinsics.f(bVar.getSerializedName(), str)) {
                    if (bVar == null) {
                        return r020.b.Trail;
                    }
                    return bVar;
                }
            }
            bVar = null;
            if (bVar == null) {
                return r020.b.Trail;
            }
            return bVar;
        }

        private a() {
        }
    }
}
