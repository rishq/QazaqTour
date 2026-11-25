package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;
import java.time.format.DateTimeFormatter;
import java.util.List;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class km00 {
    public static final IntRange b = new IntRange(6, 18, 1);
    public static final DateTimeFormatter c = DateTimeFormatter.ofPattern("h a");
    public static final DateTimeFormatter d = DateTimeFormatter.ofPattern("HH:mm");
    public static final List e = iz4.j(Integer.valueOf(R.string.january_abbreviated), Integer.valueOf(R.string.february_abbreviated), Integer.valueOf(R.string.march_abbreviated), Integer.valueOf(R.string.april_abbreviated), Integer.valueOf(R.string.may_abbreviated), Integer.valueOf(R.string.june_abbreviated), Integer.valueOf(R.string.july_abbreviated), Integer.valueOf(R.string.august_abbreviated), Integer.valueOf(R.string.september_abbreviated), Integer.valueOf(R.string.october_abbreviated), Integer.valueOf(R.string.november_abbreviated), Integer.valueOf(R.string.december_abbreviated));
    public final Context a;

    public km00(Context context) {
        this.a = context;
    }
}
