package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fgu extends ggu implements Iterator {
    public egu b;
    public boolean c = true;
    public final /* synthetic */ hgu d;

    public fgu(hgu hguVar) {
        this.d = hguVar;
    }

    @Override // defpackage.ggu
    public final void a(egu eguVar) {
        egu eguVar2 = this.b;
        if (eguVar == eguVar2) {
            egu eguVar3 = eguVar2.e;
            this.b = eguVar3;
            this.c = eguVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c) {
            return this.d.b != null;
        }
        egu eguVar = this.b;
        return (eguVar == null || eguVar.d == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.c) {
            this.c = false;
            egu eguVar = this.d.b;
            this.b = eguVar;
            return eguVar;
        }
        egu eguVar2 = this.b;
        egu eguVar3 = eguVar2 != null ? eguVar2.d : null;
        this.b = eguVar3;
        return eguVar3;
    }
}
