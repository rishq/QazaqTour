package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dns extends bns {
    public final Object[] b;

    public dns(ckl cklVar, Object[] objArr) {
        super(cklVar);
        this.b = objArr;
    }

    public final ArrayList a() {
        bns mnsVar;
        Object[] objArr = this.b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            obj.getClass();
            Class<?> cls = obj.getClass();
            List list = zms.a;
            if (Enum.class.isAssignableFrom(cls)) {
                mnsVar = new qns(null, (Enum) obj);
            } else if (obj instanceof Annotation) {
                mnsVar = new cns(null, (Annotation) obj);
            } else if (obj instanceof Object[]) {
                mnsVar = new dns(null, (Object[]) obj);
            } else {
                mnsVar = obj instanceof Class ? new mns(null, (Class) obj) : new sns(null, obj);
            }
            arrayList.add(mnsVar);
        }
        return arrayList;
    }
}
