package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static final void a() {
        File[] fileArrListFiles;
        if (qp6.a.contains(r.class)) {
            return;
        }
        try {
            if (bb20.Z()) {
                return;
            }
            File fileE = pjf.E();
            byte b = 0;
            if (fileE == null) {
                fileArrListFiles = new File[0];
            } else {
                fileArrListFiles = fileE.listFiles(new b8a((byte) 3));
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
            }
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file : fileArrListFiles) {
                arrayList.add(wq60.K(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((jtg) obj).a()) {
                    arrayList2.add(obj);
                }
            }
            List listB0 = CollectionsKt.B0(arrayList2, new p((byte) 0));
            JSONArray jSONArray = new JSONArray();
            Iterator it = ixr.l(0, Math.min(listB0.size(), 5)).iterator();
            while (((oug) it).d) {
                jSONArray.put(listB0.get(((hug) it).nextInt()));
            }
            pjf.U("anr_reports", jSONArray, new q(listB0, b));
        } catch (Throwable th) {
            qp6.a(r.class, th);
        }
    }
}
