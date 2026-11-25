package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fq20 {
    public static final lfg a = new lfg(3, new int[]{0, 2, 1});
    public static final lfg b = new lfg(5, new int[]{0, 2, 1, 3, 4});
    public static final lfg c = new lfg(6, new int[]{0, 2, 1, 5, 3, 4});
    public static final lfg d = lfg.b(2, 1, 6, 5, 3, 4);
    public static final lfg e = lfg.b(2, 1, 7, 5, 6, 3, 4);

    public static f2l a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = va20.a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                sm30.I("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(qcq.d(new lop(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e2) {
                    sm30.J("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new cq20(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new f2l(arrayList);
    }
}
