package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m5r {
    public static final bqj a;

    static {
        bqj bqjVar = new bqj();
        uos uosVar = tos.a;
        ceh cehVarB = uosVar.b(String.class);
        cn3.q0(adx.a);
        bqjVar.put(cehVarB, gdx.a);
        ceh cehVarB2 = uosVar.b(Character.TYPE);
        ei4.a.getClass();
        bqjVar.put(cehVarB2, ti4.a);
        bqjVar.put(uosVar.b(char[].class), ci4.c);
        ceh cehVarB3 = uosVar.b(Double.TYPE);
        kl9.a.getClass();
        bqjVar.put(cehVarB3, ql9.a);
        bqjVar.put(uosVar.b(double[].class), hl9.c);
        ceh cehVarB4 = uosVar.b(Float.TYPE);
        ccd.a.getClass();
        bqjVar.put(cehVarB4, fcd.a);
        bqjVar.put(uosVar.b(float[].class), bcd.c);
        ceh cehVarB5 = uosVar.b(Long.TYPE);
        uij.a.getClass();
        bqjVar.put(cehVarB5, ojj.a);
        bqjVar.put(uosVar.b(long[].class), tij.c);
        ceh cehVarB6 = uosVar.b(l610.class);
        l610.c.getClass();
        bqjVar.put(cehVarB6, p610.a);
        ceh cehVarB7 = uosVar.b(Integer.TYPE);
        dug.a.getClass();
        bqjVar.put(cehVarB7, sug.a);
        bqjVar.put(uosVar.b(int[].class), cug.c);
        ceh cehVarB8 = uosVar.b(f610.class);
        f610.c.getClass();
        bqjVar.put(cehVarB8, j610.a);
        ceh cehVarB9 = uosVar.b(Short.TYPE);
        a8w.a.getClass();
        bqjVar.put(cehVarB9, b8w.a);
        bqjVar.put(uosVar.b(short[].class), z7w.c);
        ceh cehVarB10 = uosVar.b(u610.class);
        u610.c.getClass();
        bqjVar.put(cehVarB10, y610.a);
        ceh cehVarB11 = uosVar.b(Byte.TYPE);
        jr3.a.getClass();
        bqjVar.put(cehVarB11, lr3.a);
        bqjVar.put(uosVar.b(byte[].class), ar3.c);
        ceh cehVarB12 = uosVar.b(v510.class);
        v510.c.getClass();
        bqjVar.put(cehVarB12, z510.a);
        ceh cehVarB13 = uosVar.b(Boolean.TYPE);
        hg3.a.getClass();
        bqjVar.put(cehVarB13, ig3.a);
        bqjVar.put(uosVar.b(boolean[].class), gg3.c);
        ceh cehVarB14 = uosVar.b(Unit.class);
        Unit.a.getClass();
        bqjVar.put(cehVarB14, pb10.b);
        bqjVar.put(uosVar.b(Void.class), c7n.a);
        try {
            ceh cehVarB15 = uosVar.b(wu9.class);
            wu9.c.getClass();
            bqjVar.put(cehVarB15, bv9.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            ceh cehVarB16 = tos.a.b(osg.class);
            osg osgVar = osg.d;
            bqjVar.put(cehVarB16, xsg.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            bqjVar.put(tos.a.b(mb20.class), ob20.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            bqjVar.put(tos.a.b(m610.class), o610.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            bqjVar.put(tos.a.b(g610.class), i610.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            bqjVar.put(tos.a.b(v610.class), x610.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        try {
            bqjVar.put(tos.a.b(w510.class), y510.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused7) {
        }
        a = bqjVar.b();
    }

    public static final void a(String str) {
        for (egh eghVar : (dqj) a.values()) {
            if (str.equals(eghVar.getDescriptor().i())) {
                StringBuilder sbU = u.u("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbU.append(tos.a.b(eghVar.getClass()).A());
                sbU.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                k530.l(ndx.c(sbU.toString()));
                return;
            }
        }
    }
}
