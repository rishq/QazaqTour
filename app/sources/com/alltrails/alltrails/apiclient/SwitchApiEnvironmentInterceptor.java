package com.alltrails.alltrails.apiclient;

import defpackage.far;
import defpackage.k530;
import defpackage.kbt;
import defpackage.m5g;
import defpackage.m6t;
import defpackage.mn3;
import defpackage.mvg;
import defpackage.n5g;
import defpackage.n6t;
import defpackage.nn3;
import defpackage.nvg;
import defpackage.ri1;
import defpackage.w1s;
import kotlin.Metadata;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/alltrails/alltrails/apiclient/SwitchApiEnvironmentInterceptor;", "Lnvg;", "Lfar;", "proceedHandlingIOException", "<init>", "(Lfar;)V", "Lmvg;", "chain", "Lkbt;", "replaceHostUrl", "(Lmvg;)Lkbt;", "proceedWithOriginalRequest", "intercept", "Lfar;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SwitchApiEnvironmentInterceptor implements nvg {
    public static final int $stable = 8;
    private final far proceedHandlingIOException;

    public SwitchApiEnvironmentInterceptor(far farVar) {
        farVar.getClass();
        this.proceedHandlingIOException = farVar;
    }

    private final kbt proceedWithOriginalRequest(mvg chain) {
        return far.a(this.proceedHandlingIOException, chain, ((w1s) chain).e);
    }

    private final kbt replaceHostUrl(mvg chain) {
        n6t n6tVarB = ((w1s) chain).e;
        n5g n5gVar = n6tVarB.a;
        String str = n5gVar.d;
        String str2 = n5gVar.i;
        ri1.a.getClass();
        String strB = ri1.b();
        n5g n5gVarC = null;
        String strQ = strB != null ? c.q(str2, str, strB, false) : null;
        far farVar = this.proceedHandlingIOException;
        if (strQ != null) {
            try {
                m5g m5gVar = new m5g();
                m5gVar.f(null, strQ);
                n5gVarC = m5gVar.c();
            } catch (IllegalArgumentException unused) {
            }
            if (n5gVarC != null) {
                m6t m6tVarB = n6tVarB.b();
                m6tVarB.a = n5gVarC;
                n6tVarB = m6tVarB.b();
            }
        }
        return far.a(farVar, chain, n6tVarB);
    }

    @Override // defpackage.nvg
    public kbt intercept(mvg chain) {
        chain.getClass();
        nn3.Companion.getClass();
        if (mn3.a() == nn3.Prod) {
            return proceedWithOriginalRequest(chain);
        }
        ri1.a.getClass();
        boolean zContains = ri1.d().contains(((w1s) chain).e.a.d);
        if (zContains) {
            return replaceHostUrl(chain);
        }
        if (!zContains) {
            return proceedWithOriginalRequest(chain);
        }
        k530.a();
        return null;
    }
}
