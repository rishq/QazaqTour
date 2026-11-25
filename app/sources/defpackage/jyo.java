package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jyo extends zvz {
    public final /* synthetic */ kyo j;

    public jyo(kyo kyoVar) {
        this.j = kyoVar;
    }

    @Override // defpackage.zvz
    public final boolean x(Object obj, Object obj2) {
        syo syoVar = (syo) obj;
        syo syoVar2 = (syo) obj2;
        syoVar.getClass();
        syoVar2.getClass();
        boolean z = syoVar instanceof ryo;
        kyo kyoVar = this.j;
        if (z && (syoVar2 instanceof ryo)) {
            return kyoVar.g.x(((ryo) syoVar).a, ((ryo) syoVar2).a);
        }
        if ((syoVar instanceof qyo) && (syoVar2 instanceof qyo)) {
            return kyoVar.j.x(((qyo) syoVar).a, ((qyo) syoVar2).a);
        }
        return false;
    }

    @Override // defpackage.zvz
    public final boolean y(Object obj, Object obj2) {
        syo syoVar = (syo) obj;
        syo syoVar2 = (syo) obj2;
        syoVar.getClass();
        syoVar2.getClass();
        boolean z = syoVar instanceof ryo;
        kyo kyoVar = this.j;
        if (z && (syoVar2 instanceof ryo)) {
            return kyoVar.g.y(((ryo) syoVar).a, ((ryo) syoVar2).a);
        }
        if ((syoVar instanceof qyo) && (syoVar2 instanceof qyo)) {
            return kyoVar.j.y(((qyo) syoVar).a, ((qyo) syoVar2).a);
        }
        return false;
    }
}
