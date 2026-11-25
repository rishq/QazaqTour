package defpackage;

import com.google.gson.annotations.SerializedName;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014¨\u0006\u001a"}, d2 = {"Lw620;", "", "<init>", "()V", "", "monthDescription", "()Ljava/lang/String;", "", "value", "D", "getValue", "()D", "setValue", "(D)V", "", "year", "I", "getYear", "()I", "setYear", "(I)V", "month", "getMonth", "setMonth", "Companion", "a", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final class w620 {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("MMM yyyy");

    @SerializedName("month")
    private int month;

    @SerializedName("value")
    private double value;

    @SerializedName("year")
    private int year;

    public final int getMonth() {
        return this.month;
    }

    public final double getValue() {
        return this.value;
    }

    public final int getYear() {
        return this.year;
    }

    public final String monthDescription() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.year, this.month - 1, 1);
        String str = dateFormat.format(calendar.getTime());
        str.getClass();
        return str;
    }

    public final void setMonth(int i) {
        this.month = i;
    }

    public final void setValue(double d) {
        this.value = d;
    }

    public final void setYear(int i) {
        this.year = i;
    }
}
