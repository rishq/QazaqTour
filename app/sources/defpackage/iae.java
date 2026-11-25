package defpackage;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iae implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ iae(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((hw6) obj).getClass();
                l18 l18Var = (l18) obj5;
                doj dojVar = (doj) obj2;
                zae zaeVar = (zae) obj4;
                Bundle bundleB = ((nml) obj3).i.b();
                return l18Var.a(dojVar, zaeVar, bundleB != null ? bundleB.getString("SectionphotoCursorArg") : null);
            case 1:
                ((hw6) obj).getClass();
                l18 l18Var2 = (l18) obj5;
                doj dojVar2 = (doj) obj2;
                zae zaeVar2 = (zae) obj4;
                Bundle bundleB2 = ((nml) obj3).i.b();
                return l18Var2.a(dojVar2, zaeVar2, bundleB2 != null ? bundleB2.getString("SectionphotoCursorArg") : null);
            case 2:
                ((hw6) obj).getClass();
                l18 l18Var3 = (l18) obj5;
                doj dojVar3 = (doj) obj2;
                zae zaeVar3 = (zae) obj4;
                Bundle bundleB3 = ((nml) obj3).i.b();
                return l18Var3.a(dojVar3, zaeVar3, bundleB3 != null ? bundleB3.getString("SectionphotoCursorArg") : null);
            case 3:
                ((hw6) obj).getClass();
                l18 l18Var4 = (l18) obj5;
                doj dojVar4 = (doj) obj2;
                zae zaeVar4 = (zae) obj4;
                Bundle bundleB4 = ((nml) obj3).i.b();
                return l18Var4.a(dojVar4, zaeVar4, bundleB4 != null ? bundleB4.getString("SectionphotoCursorArg") : null);
            default:
                ((gj9) obj).getClass();
                sqw sqwVar = (sqw) obj4;
                e64 e64Var = new e64(((u7e) obj5).a, sqwVar, (Function1) obj3, (byte) 9);
                pp ppVar = new pp((Object) e64Var, (Object) sqwVar, (byte) 5);
                l8i l8iVar = (l8i) obj2;
                l8iVar.getLifecycle().a(ppVar);
                return new as(e64Var, l8iVar, ppVar, (byte) 14);
        }
    }
}
