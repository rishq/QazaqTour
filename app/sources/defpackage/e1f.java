package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class e1f extends m33 implements qh1 {
    private static volatile Executor zaa;
    private final jq4 zab;
    private final Set zac;
    private final Account zad;

    /* JADX WARN: Illegal instructions before constructor call */
    public e1f(Context context, Looper looper, int i, jq4 jq4Var, l06 l06Var, s4o s4oVar) {
        i070 i070VarA = f1f.a(context);
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        cn1.x(l06Var);
        cn1.x(s4oVar);
        super(context, looper, i070VarA, googleApiAvailability, i, new vo30((Object) l06Var, (byte) 0), new fe20(s4oVar, (byte) 4), jq4Var.e);
        this.zab = jq4Var;
        this.zad = null;
        Set<Scope> set = jq4Var.b;
        Set<Scope> setValidateScopes = validateScopes(set);
        Iterator<Scope> it = setValidateScopes.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                k530.f("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.zac = setValidateScopes;
    }

    public static void zag(Executor executor) {
        zaa = executor;
    }

    @Override // defpackage.m33
    public final Account getAccount() {
        return this.zad;
    }

    @Override // defpackage.m33
    public Executor getBindServiceExecutor() {
        return zaa;
    }

    public final jq4 getClientSettings() {
        return this.zab;
    }

    public Feature[] getRequiredFeatures() {
        return new Feature[0];
    }

    @Override // defpackage.m33
    public final Set<Scope> getScopes() {
        return this.zac;
    }

    @Override // defpackage.qh1
    public Set<Scope> getScopesForConnectionlessNonSignIn() {
        return requiresSignIn() ? this.zac : Collections.EMPTY_SET;
    }

    public Set<Scope> validateScopes(Set<Scope> set) {
        return set;
    }
}
