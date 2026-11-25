package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gco {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final r3y e;
    public final swf f;
    public final Function0 g;
    public final Function0 h;
    public final Function0 i;
    public final Function0 j;
    public final zk60 k;
    public final ConcurrentHashMap l;
    public final v2y m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;
    public final ArrayList q;
    public boolean r;
    public final eco s;
    public final v2y t;
    public final v2y u;
    public final v2y v;
    public final v2y w;

    /* JADX WARN: Type inference failed for: r6v8, types: [eco] */
    public gco(euw euwVar, skd skdVar, String str, String str2, r3y r3yVar, swf swfVar, b9o b9oVar, b9o b9oVar2, b9o b9oVar3, hrm hrmVar) {
        final byte b = 1;
        zk60 zk60Var = new zk60((byte) 1);
        euwVar.getClass();
        skdVar.getClass();
        hrmVar.getClass();
        this.a = "io.embrace.android.embracesdk.core";
        this.b = "9.2.0";
        this.c = str;
        this.d = str2;
        this.e = r3yVar;
        this.f = swfVar;
        this.g = b9oVar;
        this.h = b9oVar2;
        this.i = b9oVar3;
        this.j = hrmVar;
        this.k = zk60Var;
        this.l = new ConcurrentHashMap();
        final byte b2 = 0;
        this.m = myh.b(new Function0(this) { // from class: eco
            public final /* synthetic */ gco c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                gco gcoVar = this.c;
                switch (b3) {
                    case 0:
                        return gco.b(gcoVar);
                    case 1:
                        return Boolean.valueOf(gcoVar.r);
                    case 2:
                        return new a8a(gcoVar.g, gcoVar.h, (String) gcoVar.m.getValue(), (sq8) gcoVar.t.getValue());
                    default:
                        return new fl5(gcoVar.f, gcoVar.i, (dp8) gcoVar.v.getValue());
                }
            }
        });
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = true;
        this.s = new Function0(this) { // from class: eco
            public final /* synthetic */ gco c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b;
                gco gcoVar = this.c;
                switch (b3) {
                    case 0:
                        return gco.b(gcoVar);
                    case 1:
                        return Boolean.valueOf(gcoVar.r);
                    case 2:
                        return new a8a(gcoVar.g, gcoVar.h, (String) gcoVar.m.getValue(), (sq8) gcoVar.t.getValue());
                    default:
                        return new fl5(gcoVar.f, gcoVar.i, (dp8) gcoVar.v.getValue());
                }
            }
        };
        this.t = myh.b(new o0o(euwVar, this, (byte) 4));
        final byte b3 = 2;
        this.u = myh.b(new Function0(this) { // from class: eco
            public final /* synthetic */ gco c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                gco gcoVar = this.c;
                switch (b4) {
                    case 0:
                        return gco.b(gcoVar);
                    case 1:
                        return Boolean.valueOf(gcoVar.r);
                    case 2:
                        return new a8a(gcoVar.g, gcoVar.h, (String) gcoVar.m.getValue(), (sq8) gcoVar.t.getValue());
                    default:
                        return new fl5(gcoVar.f, gcoVar.i, (dp8) gcoVar.v.getValue());
                }
            }
        });
        this.v = myh.b(new o0o(skdVar, this, (byte) 5));
        final byte b4 = 3;
        this.w = myh.b(new Function0(this) { // from class: eco
            public final /* synthetic */ gco c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                gco gcoVar = this.c;
                switch (b5) {
                    case 0:
                        return gco.b(gcoVar);
                    case 1:
                        return Boolean.valueOf(gcoVar.r);
                    case 2:
                        return new a8a(gcoVar.g, gcoVar.h, (String) gcoVar.m.getValue(), (sq8) gcoVar.t.getValue());
                    default:
                        return new fl5(gcoVar.f, gcoVar.i, (dp8) gcoVar.v.getValue());
                }
            }
        });
    }

    public static final String b(gco gcoVar) {
        a4a a4aVar = a4a.a;
        Function0 function0 = gcoVar.j;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-process-identifier-init");
        }
        try {
            return (String) function0.invoke();
        } finally {
            if (z) {
                Trace.endSection();
            }
        }
    }

    public final void a() {
        this.r = false;
    }
}
