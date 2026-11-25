package defpackage;

import android.content.Context;
import com.google.android.filament.Engine;
import com.google.android.filament.IndirectLight;
import com.google.android.filament.Skybox;
import com.google.android.filament.utils.IBLPrefilterContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ssa {
    public final Engine a;
    public final Context b;
    public final to6 c;
    public final f6g d;
    public final ArrayList e;

    public ssa(Engine engine, Context context) {
        pi9 pi9Var = pi9.a;
        mj6 mj6VarJ = al6.J(yn8.b);
        engine.getClass();
        context.getClass();
        this.a = engine;
        this.b = context;
        this.c = mj6VarJ;
        this.d = new f6g(engine);
        this.e = new ArrayList();
    }

    public final void a() {
        try {
            ect ectVar = gct.c;
            al6.Z(this.c, null);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
        ArrayList arrayList = this.e;
        Iterator it = CollectionsKt.M0(arrayList).iterator();
        while (it.hasNext()) {
            b((rsa) it.next());
        }
        arrayList.clear();
        f6g f6gVar = this.d;
        try {
            ect ectVar3 = gct.c;
            ((IBLPrefilterContext.SpecularFilter) f6gVar.c.getValue()).destroy();
            Unit unit2 = Unit.a;
        } catch (Throwable unused2) {
            ect ectVar4 = gct.c;
        }
        try {
            ((IBLPrefilterContext.EquirectangularToCubemap) f6gVar.b.getValue()).destroy();
            Unit unit3 = Unit.a;
        } catch (Throwable unused3) {
            ect ectVar5 = gct.c;
        }
        try {
            ((IBLPrefilterContext) f6gVar.a.getValue()).destroy();
            Unit unit4 = Unit.a;
        } catch (Throwable unused4) {
            ect ectVar6 = gct.c;
        }
    }

    public final void b(rsa rsaVar) {
        rsaVar.getClass();
        IndirectLight indirectLight = rsaVar.a;
        Engine engine = this.a;
        if (indirectLight != null) {
            engine.getClass();
            try {
                ect ectVar = gct.c;
                engine.destroyIndirectLight(indirectLight);
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
        }
        Skybox skybox = rsaVar.b;
        if (skybox != null) {
            engine.getClass();
            try {
                ect ectVar3 = gct.c;
                engine.destroySkybox(skybox);
                Unit unit2 = Unit.a;
            } catch (Throwable unused2) {
                ect ectVar4 = gct.c;
            }
        }
        this.e.remove(rsaVar);
    }
}
