package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e9c extends sl6 {
    public final usk a;
    public final hni b;

    public e9c(usk uskVar, hni hniVar) {
        this.a = uskVar;
        this.b = hniVar;
    }

    @Override // defpackage.sl6
    public final tl6 a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, yct yctVar) {
        type.getClass();
        annotationArr2.getClass();
        hni hniVar = this.b;
        return new mxt(this.a, zti.P(hniVar.a.b, type), hniVar);
    }

    @Override // defpackage.sl6
    public final tl6 b(Type type, Annotation[] annotationArr, yct yctVar) {
        annotationArr.getClass();
        hni hniVar = this.b;
        return new tb60(zti.P(hniVar.a.b, type), hniVar, false, (byte) 26);
    }
}
