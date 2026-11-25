package defpackage;

import com.google.gson.annotations.SerializedName;
import com.mapbox.common.HttpHeaders;
import java.text.DateFormat;
import java.util.GregorianCalendar;
import java.util.SimpleTimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lv620;", "", "<init>", "()V", "", "dateDescription", "()Ljava/lang/String;", "", "value", "D", "getValue", "()D", "setValue", "(D)V", "", "mapRemoteId", "J", "getMapRemoteId", "()J", "setMapRemoteId", "(J)V", HttpHeaders.DATE, "Ljava/lang/String;", "getDate", "setDate", "(Ljava/lang/String;)V", "Companion", "a", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final class v620 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DateFormat dateFormat = DateFormat.getDateInstance(2);

    @SerializedName(HttpHeaders.DATE)
    private String date;

    @SerializedName("at_map_id")
    private long mapRemoteId;

    @SerializedName("value")
    private double value;

    public final String dateDescription() {
        if (this.date == null) {
            return "";
        }
        String str = this.date;
        SimpleTimeZone simpleTimeZone = hyg.c;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        hyg.b(str, gregorianCalendar);
        String str2 = dateFormat.format(gregorianCalendar.getTime());
        str2.getClass();
        return str2;
    }

    public final String getDate() {
        return this.date;
    }

    public final long getMapRemoteId() {
        return this.mapRemoteId;
    }

    public final double getValue() {
        return this.value;
    }

    public final void setDate(String str) {
        this.date = str;
    }

    public final void setMapRemoteId(long j) {
        this.mapRemoteId = j;
    }

    public final void setValue(double d) {
        this.value = d;
    }

    /* JADX INFO: renamed from: v620$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DateFormat getDateFormat() {
            return v620.dateFormat;
        }

        private Companion() {
        }
    }
}
