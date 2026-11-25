package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hn8 implements wlf, ylf {
    public final ah5 a;
    public final Context b;
    public final Cfor c;
    public final Set d;
    public final Executor e;

    public hn8(Context context, String str, Set set, Cfor cfor, Executor executor) {
        this.a = new ah5(context, str, (byte) 1);
        this.d = set;
        this.e = executor;
        this.c = cfor;
        this.b = context;
    }

    public final w470 a() {
        if (!jiz.h(this.b)) {
            return Tasks.d("");
        }
        return Tasks.b(this.e, new ve(this, (byte) 1));
    }

    public final void b() {
        if (this.d.size() <= 0) {
            Tasks.d(null);
        } else if (!jiz.h(this.b)) {
            Tasks.d(null);
        } else {
            Tasks.b(this.e, new pq5(this, (byte) 2));
        }
    }
}
