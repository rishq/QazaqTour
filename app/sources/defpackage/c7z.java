package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c7z {
    public static WeakReference c;
    public c9j a;
    public final ScheduledThreadPoolExecutor b;

    public c7z(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = scheduledThreadPoolExecutor;
    }

    public final synchronized x6z a() {
        String str;
        x6z x6zVar;
        c9j c9jVar = this.a;
        synchronized (((ArrayDeque) c9jVar.d)) {
            str = (String) ((ArrayDeque) c9jVar.d).peek();
        }
        Pattern pattern = x6z.d;
        x6zVar = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                x6zVar = new x6z(strArrSplit[0], strArrSplit[1]);
            }
        }
        return x6zVar;
    }
}
