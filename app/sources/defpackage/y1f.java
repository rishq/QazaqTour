package defpackage;

import android.accounts.Account;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y1f {
    public final HashSet a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public String e;
    public final Account f;
    public final String g;
    public final HashMap h;
    public String i;

    public y1f(GoogleSignInOptions googleSignInOptions) {
        this.a = new HashSet();
        this.h = new HashMap();
        cn1.x(googleSignInOptions);
        this.a = new HashSet(googleSignInOptions.c);
        this.b = googleSignInOptions.f;
        this.c = googleSignInOptions.g;
        this.d = googleSignInOptions.e;
        this.e = googleSignInOptions.h;
        this.f = googleSignInOptions.d;
        this.g = googleSignInOptions.i;
        this.h = GoogleSignInOptions.e0(googleSignInOptions.j);
        this.i = googleSignInOptions.k;
    }

    public final GoogleSignInOptions a() {
        Scope scope = GoogleSignInOptions.p;
        HashSet hashSet = this.a;
        if (hashSet.contains(scope)) {
            Scope scope2 = GoogleSignInOptions.o;
            if (hashSet.contains(scope2)) {
                hashSet.remove(scope2);
            }
        }
        if (this.d && (this.f == null || !hashSet.isEmpty())) {
            hashSet.add(GoogleSignInOptions.n);
        }
        return new GoogleSignInOptions(3, new ArrayList(hashSet), this.f, this.d, this.b, this.c, this.e, this.g, this.h, this.i);
    }

    public final void b() {
        this.a.add(GoogleSignInOptions.m);
    }

    public final void c(String str) {
        boolean z = true;
        this.d = true;
        cn1.u(str);
        String str2 = this.e;
        if (str2 != null && !str2.equals(str)) {
            z = false;
        }
        cn1.o("two different server client ids provided", z);
        this.e = str;
    }

    public y1f() {
        this.a = new HashSet();
        this.h = new HashMap();
    }
}
