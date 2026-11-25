package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xpj extends zpj implements Iterator, efh {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xpj(bqj bqjVar, boolean z) {
        super(bqjVar);
        this.f = (byte) 0;
    }

    public void d(StringBuilder sb) {
        int i = this.b;
        bqj bqjVar = (bqj) this.e;
        if (i >= bqjVar.g) {
            ea20.f();
            return;
        }
        this.b = i + 1;
        this.c = i;
        Object obj = bqjVar.b[i];
        if (obj == bqjVar) {
            sb.append("(this Map)");
        } else {
            sb.append(obj);
        }
        sb.append('=');
        Object[] objArr = bqjVar.c;
        objArr.getClass();
        Object obj2 = objArr[this.c];
        if (obj2 == bqjVar) {
            sb.append("(this Map)");
        } else {
            sb.append(obj2);
        }
        c();
    }

    public int e() {
        int i = this.b;
        bqj bqjVar = (bqj) this.e;
        if (i >= bqjVar.g) {
            ea20.f();
            return 0;
        }
        this.b = i + 1;
        this.c = i;
        Object obj = bqjVar.b[i];
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object[] objArr = bqjVar.c;
        objArr.getClass();
        Object obj2 = objArr[this.c];
        int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        c();
        return iHashCode2;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f) {
            case 0:
                b();
                int i = this.b;
                bqj bqjVar = (bqj) this.e;
                if (i >= bqjVar.g) {
                    ea20.f();
                    return null;
                }
                this.b = i + 1;
                this.c = i;
                ypj ypjVar = new ypj(bqjVar, i);
                c();
                return ypjVar;
            default:
                b();
                int i2 = this.b;
                bqj bqjVar2 = (bqj) this.e;
                if (i2 >= bqjVar2.g) {
                    ea20.f();
                    return null;
                }
                this.b = i2 + 1;
                this.c = i2;
                Object[] objArr = bqjVar2.c;
                objArr.getClass();
                Object obj = objArr[this.c];
                c();
                return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xpj(bqj bqjVar, byte b) {
        super(bqjVar);
        this.f = b;
    }
}
