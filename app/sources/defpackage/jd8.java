package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jd8 extends zut {
    public final /* synthetic */ byte a;
    public final Object b;

    public jd8(ofy ofyVar, byte b) {
        this.a = b;
        ofyVar.getClass();
        switch (b) {
            case 1:
                this.b = ofyVar;
                break;
            default:
                this.b = ofyVar;
                break;
        }
    }

    @Override // defpackage.zut
    public void a(q0e q0eVar) {
        switch (this.a) {
            case 0:
                q0eVar.getClass();
                y.e("DbOTC.Callback", "onCreate - " + q0eVar.i());
                break;
            case 1:
                q0eVar.getClass();
                ofy ofyVar = (ofy) this.b;
                tfj.b(ofyVar.a(), "UserDatabase", "onCreate - " + q0eVar.i() + " - " + q0eVar.j(), null, 12);
                ht10 ht10Var = new ht10(1, 107, ofyVar);
                ht10Var.d = true;
                ht10Var.a(q0eVar);
                break;
            default:
                super.a(q0eVar);
                break;
        }
    }

    @Override // defpackage.zut
    public void b(q0e q0eVar) {
        switch (this.a) {
            case 0:
                q0eVar.getClass();
                tfj tfjVarA = ((ofy) this.b).a();
                qfj qfjVar = qfj.ERROR;
                IllegalStateException illegalStateException = new IllegalStateException("Destructive migration of the map Tiles DB");
                String strI = q0eVar.i();
                if (strI == null) {
                    strI = "UNKNOWN";
                }
                tfjVarA.m(qfjVar, "DbOTC.Callback", "Map Tiles DB destructive migration", illegalStateException, sjk.e(new Pair("db_path", strI), new Pair("db_is_open", Boolean.valueOf(q0eVar.isOpen())), new Pair("db_version", Integer.valueOf(q0eVar.j()))), luv.b(pfj.a));
                break;
            default:
                super.b(q0eVar);
                break;
        }
    }

    @Override // defpackage.zut
    public final void c(q0e q0eVar) {
        byte b = this.a;
        Object obj = this.b;
        q0eVar.getClass();
        switch (b) {
            case 0:
                y.e("DbOTC.Callback", "onOpen - " + q0eVar.i() + " - " + q0eVar.j());
                break;
            case 1:
                tfj.b(((ofy) obj).a(), "UserDatabase", "onOpen - " + q0eVar.i() + " - " + q0eVar.j(), null, 12);
                break;
            default:
                ((ucr) obj).invoke(q0eVar);
                break;
        }
    }

    public jd8(ucr ucrVar) {
        this.a = (byte) 2;
        this.b = ucrVar;
    }
}
