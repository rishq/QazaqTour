package defpackage;

import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u4w implements bih, AutoCloseable {
    public final SharedPreferences.Editor b;
    public final t7a c;

    public u4w(SharedPreferences.Editor editor, t7a t7aVar) {
        editor.getClass();
        t7aVar.getClass();
        this.b = editor;
        this.c = t7aVar;
    }

    @Override // defpackage.bih
    public final void U0(String str, Map map) {
        String strC;
        if (map != null) {
            mgh mghVar = KTypeProjection.c;
            fgh fghVarB = tos.b(String.class);
            mghVar.getClass();
            KTypeProjection kTypeProjectionA = mgh.a(fghVarB);
            KTypeProjection kTypeProjectionA2 = mgh.a(tos.b(String.class));
            uos uosVar = tos.a;
            egh eghVarH0 = jq6.h0(uosVar.m(uosVar.b(Map.class), Arrays.asList(kTypeProjectionA, kTypeProjectionA2), false));
            this.c.getClass();
            strC = c7a.a.c(eghVarH0, map);
        } else {
            strC = null;
        }
        this.b.putString(str, strC);
    }

    @Override // defpackage.bih
    public final void W0(String str, Integer num) {
        str.getClass();
        this.b.putInt(str, num.intValue());
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.apply();
    }

    @Override // defpackage.bih
    public final void d1(Long l) {
        this.b.putLong("io.embrace.installtimestamp", l.longValue());
    }

    @Override // defpackage.bih
    public final void putString(String str, String str2) {
        str.getClass();
        this.b.putString(str, str2);
    }

    @Override // defpackage.bih
    public final void putStringSet(String str, Set set) {
        this.b.putStringSet(str, set);
    }
}
