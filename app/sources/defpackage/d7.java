package defpackage;

import com.facebook.AccessToken;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d7 {
    public final /* synthetic */ e7 a;
    public final /* synthetic */ AccessToken b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ HashSet d;
    public final /* synthetic */ HashSet e;
    public final /* synthetic */ HashSet f;
    public final /* synthetic */ g7 g;

    public /* synthetic */ d7(e7 e7Var, AccessToken accessToken, AtomicBoolean atomicBoolean, HashSet hashSet, HashSet hashSet2, HashSet hashSet3, g7 g7Var) {
        this.a = e7Var;
        this.b = accessToken;
        this.c = atomicBoolean;
        this.d = hashSet;
        this.e = hashSet2;
        this.f = hashSet3;
        this.g = g7Var;
    }

    public final void a(g4f g4fVar) {
        long j;
        Date date;
        AccessToken accessToken = this.b;
        AtomicBoolean atomicBoolean = this.c;
        AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.g.e;
        e7 e7Var = this.a;
        String str = (String) e7Var.c;
        int i = e7Var.a;
        Long l = (Long) e7Var.e;
        String str2 = (String) e7Var.d;
        try {
            jy9 jy9Var = g7.g;
            if (((AccessToken) jy9Var.I().d) != null) {
                AccessToken accessToken2 = (AccessToken) jy9Var.I().d;
                if ((accessToken2 == null ? null : accessToken2.j) == accessToken.j) {
                    if (!atomicBoolean.get() && str == null && i == 0) {
                        return;
                    }
                    Date date2 = accessToken.b;
                    if (e7Var.a != 0) {
                        date = new Date(((long) e7Var.a) * 1000);
                        j = 1000;
                    } else {
                        if (e7Var.b != 0) {
                            j = 1000;
                            date2 = new Date((((long) e7Var.b) * 1000) + new Date().getTime());
                        } else {
                            j = 1000;
                        }
                        date = date2;
                    }
                    if (str == null) {
                        str = accessToken.f;
                    }
                    String str3 = str;
                    String str4 = accessToken.i;
                    String str5 = accessToken.j;
                    Collection collection = atomicBoolean.get() ? this.d : accessToken.c;
                    Collection collection2 = atomicBoolean.get() ? this.e : accessToken.d;
                    Collection collection3 = atomicBoolean.get() ? this.f : accessToken.e;
                    i7 i7Var = accessToken.g;
                    Date date3 = new Date();
                    Date date4 = l != null ? new Date(l.longValue() * j) : accessToken.k;
                    if (str2 == null) {
                        str2 = accessToken.l;
                    }
                    jy9Var.I().u(new AccessToken(str3, str4, str5, collection, collection2, collection3, i7Var, date, date3, date4, str2), true);
                }
            }
        } finally {
            atomicBoolean2.set(false);
        }
    }
}
