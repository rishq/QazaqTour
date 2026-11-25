package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dgu extends ggu implements Iterator {
    public egu b;
    public egu c;
    public final /* synthetic */ byte d;

    public dgu(egu eguVar, egu eguVar2, byte b) {
        this.d = b;
        this.b = eguVar2;
        this.c = eguVar;
    }

    @Override // defpackage.ggu
    public final void a(egu eguVar) {
        egu eguVar2;
        egu eguVar3 = this.b;
        egu eguVarB = null;
        if (eguVar3 == eguVar && eguVar == this.c) {
            this.c = null;
            this.b = null;
            eguVar3 = null;
        }
        egu eguVar4 = eguVar3;
        if (eguVar3 == eguVar) {
            switch (this.d) {
                case 0:
                    eguVar2 = eguVar3.e;
                    break;
                default:
                    eguVar2 = eguVar3.d;
                    break;
            }
            eguVar4 = eguVar2;
            this.b = eguVar4;
        }
        egu eguVar5 = this.c;
        if (eguVar5 == eguVar) {
            if (eguVar5 != eguVar4 && eguVar4 != null) {
                eguVarB = b(eguVar5);
            }
            this.c = eguVarB;
        }
    }

    public final egu b(egu eguVar) {
        switch (this.d) {
            case 0:
                return eguVar.d;
            default:
                return eguVar.e;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        egu eguVar = this.c;
        egu eguVar2 = this.b;
        this.c = (eguVar == eguVar2 || eguVar2 == null) ? null : b(eguVar);
        return eguVar;
    }
}
