package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ty3 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bz3 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ gqv e;
    public final /* synthetic */ mq10 f;
    public final /* synthetic */ ev2 g;
    public final /* synthetic */ List h;

    public /* synthetic */ ty3(bz3 bz3Var, String str, gqv gqvVar, mq10 mq10Var, ev2 ev2Var, List list, byte b) {
        this.b = b;
        this.c = bz3Var;
        this.d = str;
        this.e = gqvVar;
        this.f = mq10Var;
        this.g = ev2Var;
        this.h = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                bz3 bz3Var = this.c;
                String str = this.d;
                gqv gqvVar = this.e;
                mq10 mq10Var = this.f;
                ev2 ev2Var = this.g;
                List list = this.h;
                bz3Var.u("Use case " + str + " UPDATED", null);
                bz3Var.b.x(str, gqvVar, mq10Var, ev2Var, list);
                bz3Var.K();
                break;
            case 1:
                bz3 bz3Var2 = this.c;
                String str2 = this.d;
                gqv gqvVar2 = this.e;
                mq10 mq10Var2 = this.f;
                ev2 ev2Var2 = this.g;
                List list2 = this.h;
                bz3Var2.u("Use case " + str2 + " ACTIVE", null);
                LinkedHashMap linkedHashMap = (LinkedHashMap) bz3Var2.b.d;
                jq10 jq10Var = (jq10) linkedHashMap.get(str2);
                if (jq10Var == null) {
                    jq10Var = new jq10(gqvVar2, mq10Var2, ev2Var2, list2);
                    linkedHashMap.put(str2, jq10Var);
                }
                jq10Var.f = true;
                bz3Var2.b.x(str2, gqvVar2, mq10Var2, ev2Var2, list2);
                bz3Var2.K();
                break;
            default:
                bz3 bz3Var3 = this.c;
                String str3 = this.d;
                gqv gqvVar3 = this.e;
                mq10 mq10Var3 = this.f;
                ev2 ev2Var3 = this.g;
                List list3 = this.h;
                bz3Var3.u("Use case " + str3 + " RESET", null);
                bz3Var3.b.x(str3, gqvVar3, mq10Var3, ev2Var3, list3);
                bz3Var3.q();
                bz3Var3.D();
                bz3Var3.K();
                if (bz3Var3.f == xy3.OPENED) {
                    bz3Var3.C();
                }
                break;
        }
    }
}
