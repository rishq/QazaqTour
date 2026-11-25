package defpackage;

import android.os.Build;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class im30 implements qm30 {
    @Override // defpackage.qm30
    public final Map a() {
        Pair pair = new Pair("os_bid", Build.ID);
        Pair pair2 = new Pair("tgs", Build.TAGS);
        Pair pair3 = new Pair("os_btype", Build.TYPE);
        Pair pair4 = new Pair("os", "Android");
        Pair pair5 = new Pair("osr", Build.VERSION.RELEASE);
        Field[] fields = Build.VERSION_CODES.class.getFields();
        int i = Build.VERSION.SDK_INT;
        return sjk.e(pair, pair2, pair3, pair4, pair5, new Pair("osn", fields[i].getName()), new Pair("osv", String.valueOf(i)));
    }
}
