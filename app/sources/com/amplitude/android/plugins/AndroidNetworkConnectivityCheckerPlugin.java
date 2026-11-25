package com.amplitude.android.plugins;

import android.content.Context;
import com.amplitude.core.platform.Plugin;
import defpackage.l71;
import defpackage.ln1;
import defpackage.m71;
import defpackage.njq;
import defpackage.q3y;
import defpackage.va0;
import defpackage.ya0;
import defpackage.z930;
import defpackage.zgj;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplitude/android/plugins/AndroidNetworkConnectivityCheckerPlugin;", "Lcom/amplitude/core/platform/Plugin;", "<init>", "()V", "android"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AndroidNetworkConnectivityCheckerPlugin implements Plugin {
    public final njq b = njq.Before;
    public q3y c;

    @Override // com.amplitude.core.platform.Plugin
    public final void a(va0 va0Var) {
        super.a(va0Var);
        va0Var.f().debug("Installing AndroidNetworkConnectivityPlugin, offline feature should be supported.");
        Context context = va0Var.a.b;
        ln1.f0(va0Var.c, va0Var.f, null, new ya0(va0Var, new z930(context, va0Var.f()), null, (byte) 1), 2);
        m71 m71Var = new m71(va0Var);
        zgj zgjVarF = va0Var.f();
        context.getClass();
        zgjVarF.getClass();
        q3y q3yVar = new q3y();
        q3yVar.b = context;
        q3yVar.c = zgjVarF;
        q3yVar.d = m71Var;
        this.c = q3yVar;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            zgjVarF.debug("ACCESS_NETWORK_STATE permission not granted, skipping network listener setup");
            return;
        }
        try {
            q3yVar.G();
        } catch (Throwable th) {
            zgjVarF.warn("Error starting network listener: " + th.getMessage());
        }
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void b() {
        q3y q3yVar = this.c;
        if (q3yVar == null) {
            Intrinsics.l("networkListener");
            throw null;
        }
        l71 l71Var = (l71) q3yVar.e;
        if (l71Var == null) {
            return;
        }
        q3yVar.e = null;
        try {
            l71Var.b();
        } catch (IllegalArgumentException | IllegalStateException unused) {
        } catch (Throwable th) {
            ((zgj) q3yVar.c).warn("Error stopping network listener: " + th.getMessage());
        }
    }

    @Override // com.amplitude.core.platform.Plugin
    /* JADX INFO: renamed from: getType, reason: from getter */
    public final njq getB() {
        return this.b;
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void e(va0 va0Var) {
    }
}
