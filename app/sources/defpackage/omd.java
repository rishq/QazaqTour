package defpackage;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class omd implements kmd {
    public final a41 a;
    public final a41 b;
    public final cmd d;
    public rgl f;
    public gnd h;
    public final gnd c = new gnd(2, null, 14);
    public final mmd e = new mmd(this);
    public final ygl g = new ygl(1);

    public omd(a41 a41Var, a41 a41Var2) {
        this.a = a41Var;
        this.b = a41Var2;
        this.d = new cmd(this, a41Var2);
    }

    public final boolean b(boolean z) {
        xs2 xs2Var;
        if (g() != null) {
            gnd gndVarG = g();
            j(null);
            if (gndVarG != null) {
                gndVarG.d1(and.Active, and.Inactive);
                if (!gndVarG.b.o) {
                    gmg.b("visitAncestors called on an unattached node");
                }
                n7l n7lVar = gndVarG.b.f;
                bvh bvhVarY0 = ln1.y0(gndVarG);
                while (bvhVarY0 != null) {
                    if ((((n7l) bvhVarY0.G.g).e & 1024) != 0) {
                        while (n7lVar != null) {
                            if ((n7lVar.d & 1024) != 0) {
                                n7l n7lVarT0 = n7lVar;
                                cil cilVar = null;
                                while (n7lVarT0 != null) {
                                    if (n7lVarT0 instanceof gnd) {
                                        ((gnd) n7lVarT0).d1(and.ActiveParent, and.Inactive);
                                    } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                        int i = 0;
                                        for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                            if ((n7lVar2.d & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    n7lVarT0 = n7lVar2;
                                                } else {
                                                    if (cilVar == null) {
                                                        cilVar = new cil(new n7l[16]);
                                                    }
                                                    if (n7lVarT0 != null) {
                                                        cilVar.c(n7lVarT0);
                                                        n7lVarT0 = null;
                                                    }
                                                    cilVar.c(n7lVar2);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    n7lVarT0 = ln1.t0(cilVar);
                                }
                            }
                            n7lVar = n7lVar.f;
                        }
                    }
                    bvhVarY0 = bvhVarY0.w();
                    n7lVar = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
                }
            }
        }
        return true;
    }

    public final boolean c(int i, boolean z, boolean z2) {
        boolean z3 = true;
        if (z) {
            b(z);
        } else {
            int i2 = lmd.a[e78.I(i, this.c).ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                z3 = false;
            } else {
                if (i2 != 4) {
                    k530.a();
                    return false;
                }
                b(z);
            }
        }
        if (z3 && z2) {
            d();
        }
        return z3;
    }

    public final void d() {
        a41 a41Var = this.a;
        if (a41Var.isFocused() || a41Var.hasFocus()) {
            a41Var.clearFocus();
        } else if (a41Var.hasFocus()) {
            View viewFindFocus = a41Var.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            a41Var.clearFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0137 A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x013d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0141 A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0146 A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x014c A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x018c A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x019c A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:333:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0195 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x017e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0092 A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x009d A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9 A[ADDED_TO_REGION, LOOP:12: B:53:0x00a9->B:81:0x00f7, LOOP_START, PHI: r5
  0x00a9: PHI (r5v32 n7l) = (r5v26 n7l), (r5v33 n7l) binds: [B:52:0x00a7, B:81:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5 A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0110 A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0116 A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x011c A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0129 A[Catch: all -> 0x032f, TryCatch #0 {all -> 0x032f, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x01a4, B:142:0x01aa, B:143:0x01ad, B:145:0x01b8, B:148:0x01c6, B:152:0x01d0, B:155:0x01d6, B:156:0x01db, B:159:0x01e3, B:161:0x01e9, B:163:0x01ed, B:165:0x01f5, B:167:0x01fb, B:169:0x01ff, B:171:0x0205, B:173:0x020e, B:174:0x0212, B:175:0x0215, B:178:0x021b, B:179:0x0220, B:180:0x0223, B:182:0x0229, B:184:0x022d, B:187:0x0236, B:189:0x023e, B:196:0x0255, B:197:0x0257, B:199:0x025c, B:201:0x0260, B:224:0x02a4, B:205:0x026c, B:207:0x0272, B:209:0x0276, B:211:0x027e, B:213:0x0284, B:215:0x0288, B:217:0x028e, B:219:0x0297, B:220:0x029b, B:221:0x029e, B:225:0x02a9, B:229:0x02b9, B:231:0x02be, B:233:0x02c2, B:256:0x0306, B:237:0x02ce, B:239:0x02d4, B:241:0x02d8, B:243:0x02e0, B:245:0x02e6, B:247:0x02ea, B:249:0x02f0, B:251:0x02f9, B:252:0x02fd, B:253:0x0300, B:258:0x030d, B:260:0x0314, B:265:0x0327, B:266:0x0329, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00ab, B:58:0x00b5, B:89:0x010c, B:91:0x0110, B:61:0x00ba, B:63:0x00c0, B:65:0x00c4, B:67:0x00cc, B:69:0x00d2, B:71:0x00d6, B:73:0x00dc, B:75:0x00e5, B:76:0x00e9, B:77:0x00ec, B:80:0x00f2, B:81:0x00f7, B:82:0x00fa, B:84:0x0100, B:86:0x0104, B:92:0x0116, B:94:0x011c, B:95:0x011f, B:97:0x0129, B:100:0x0137, B:104:0x0141, B:135:0x0198, B:137:0x019c, B:107:0x0146, B:109:0x014c, B:111:0x0150, B:113:0x0158, B:115:0x015e, B:117:0x0162, B:119:0x0168, B:121:0x0171, B:122:0x0175, B:123:0x0178, B:126:0x017e, B:127:0x0183, B:128:0x0186, B:130:0x018c, B:132:0x0190, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:272:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0135 A[ADDED_TO_REGION, LOOP:16: B:99:0x0135->B:127:0x0183, LOOP_START, PHI: r12
  0x0135: PHI (r12v14 n7l) = (r12v8 n7l), (r12v15 n7l) binds: [B:98:0x0133, B:127:0x0183] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v20, types: [cil] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [cil] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v24, types: [n7l] */
    /* JADX WARN: Type inference failed for: r12v25, types: [n7l] */
    /* JADX WARN: Type inference failed for: r12v29, types: [n7l] */
    /* JADX WARN: Type inference failed for: r12v30, types: [n7l] */
    /* JADX WARN: Type inference failed for: r12v36, types: [n7l] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v46, types: [n7l] */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v69 */
    /* JADX WARN: Type inference failed for: r12v70 */
    /* JADX WARN: Type inference failed for: r12v71 */
    /* JADX WARN: Type inference failed for: r12v72 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [cil] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v42 */
    public final boolean e(KeyEvent keyEvent, Function0 function0) {
        n7l n7lVar;
        bvh bvhVarY0;
        Object obj;
        Object obj2;
        n7l n7lVar2;
        xs2 xs2Var;
        n7l n7lVarT0;
        cil cilVar;
        n7l n7lVar3;
        bvh bvhVarY1;
        Object obj3;
        Object obj4;
        xs2 xs2Var2;
        cil cilVar2;
        n7l n7lVarT1;
        xs2 xs2Var3;
        boolean z;
        gnd gndVar = this.c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                Trace.endSection();
                return false;
            }
            long jG = ta20.G(keyEvent);
            int iL = ta20.L(keyEvent);
            if (pjf.C(iL, 2)) {
                rgl rglVar = this.f;
                if (rglVar == null) {
                    rglVar = new rgl(3);
                    this.f = rglVar;
                }
                rglVar.d(jG);
            } else if (pjf.C(iL, 1)) {
                rgl rglVar2 = this.f;
                if (rglVar2 == null || !rglVar2.a(jG)) {
                    Trace.endSection();
                    return false;
                }
                rgl rglVar3 = this.f;
                if (rglVar3 != null) {
                    rglVar3.e(jG);
                }
            }
            gnd gndVarA = yg8.A(gndVar);
            if (gndVarA != null) {
                if (!gndVarA.b.o) {
                    gmg.b("visitLocalDescendants called on an unattached node");
                }
                n7l n7lVar4 = gndVarA.b;
                if ((n7lVar4.e & 9216) != 0) {
                    n7lVar2 = null;
                    for (n7l n7lVar5 = n7lVar4.g; n7lVar5 != null; n7lVar5 = n7lVar5.g) {
                        int i = n7lVar5.d;
                        if ((i & 9216) != 0) {
                            if ((i & 1024) != 0) {
                                break;
                            }
                            n7lVar2 = n7lVar5;
                        }
                    }
                } else {
                    n7lVar2 = null;
                }
                if (n7lVar2 == null) {
                    if (gndVarA == null) {
                        if (!gndVar.b.o) {
                            gmg.b("visitAncestors called on an unattached node");
                        }
                        n7lVar = gndVar.b.f;
                        bvhVarY0 = ln1.y0(gndVar);
                        loop15: while (true) {
                            if (bvhVarY0 != null) {
                                obj = null;
                                break;
                            }
                            if ((((n7l) bvhVarY0.G.g).e & 8192) != 0) {
                                while (n7lVar != null) {
                                    if ((n7lVar.d & 8192) != 0) {
                                        n7lVarT0 = n7lVar;
                                        cilVar = null;
                                        while (n7lVarT0 != null) {
                                            if (n7lVarT0 instanceof ohh) {
                                                obj = n7lVarT0;
                                                break loop15;
                                            }
                                            if ((n7lVarT0.d & 8192) == 0) {
                                            }
                                            n7lVarT0 = ln1.t0(cilVar);
                                        }
                                    }
                                    n7lVar = n7lVar.f;
                                }
                            }
                            bvhVarY0 = bvhVarY0.w();
                            if (bvhVarY0 != null) {
                            }
                        }
                        obj2 = (ohh) obj;
                        if (obj2 != null) {
                            n7lVar2 = ((n7l) obj2).b;
                        } else {
                            n7lVar2 = null;
                        }
                    } else {
                        if (!gndVarA.b.o) {
                            gmg.b("visitAncestors called on an unattached node");
                        }
                        n7lVar3 = gndVarA.b;
                        bvhVarY1 = ln1.y0(gndVarA);
                        loop11: while (true) {
                            if (bvhVarY1 != null) {
                                obj3 = null;
                                break;
                            }
                            if ((((n7l) bvhVarY1.G.g).e & 8192) != 0) {
                                while (n7lVar3 != null) {
                                    if ((n7lVar3.d & 8192) != 0) {
                                        cilVar2 = null;
                                        n7lVarT1 = n7lVar3;
                                        while (n7lVarT1 != null) {
                                            if (n7lVarT1 instanceof ohh) {
                                                obj3 = n7lVarT1;
                                                break loop11;
                                            }
                                            if ((n7lVarT1.d & 8192) == 0) {
                                            }
                                            n7lVarT1 = ln1.t0(cilVar2);
                                        }
                                    }
                                    n7lVar3 = n7lVar3.f;
                                }
                            }
                            bvhVarY1 = bvhVarY1.w();
                            if (bvhVarY1 != null) {
                            }
                        }
                        obj4 = (ohh) obj3;
                        if (obj4 != null) {
                            n7lVar2 = ((n7l) obj4).b;
                        } else {
                            if (!gndVar.b.o) {
                                gmg.b("visitAncestors called on an unattached node");
                            }
                            n7lVar = gndVar.b.f;
                            bvhVarY0 = ln1.y0(gndVar);
                            loop15: while (true) {
                                if (bvhVarY0 != null) {
                                    obj = null;
                                    break;
                                }
                                if ((((n7l) bvhVarY0.G.g).e & 8192) != 0) {
                                    while (n7lVar != null) {
                                        if ((n7lVar.d & 8192) != 0) {
                                            n7lVarT0 = n7lVar;
                                            cilVar = null;
                                            while (n7lVarT0 != null) {
                                                if (n7lVarT0 instanceof ohh) {
                                                    obj = n7lVarT0;
                                                    break loop15;
                                                }
                                                if ((n7lVarT0.d & 8192) == 0) {
                                                }
                                                n7lVarT0 = ln1.t0(cilVar);
                                            }
                                        }
                                        n7lVar = n7lVar.f;
                                    }
                                }
                                bvhVarY0 = bvhVarY0.w();
                                if (bvhVarY0 != null) {
                                }
                            }
                            obj2 = (ohh) obj;
                            if (obj2 != null) {
                                n7lVar2 = ((n7l) obj2).b;
                            } else {
                                n7lVar2 = null;
                            }
                        }
                    }
                }
            } else if (gndVarA == null) {
                if (!gndVar.b.o) {
                    gmg.b("visitAncestors called on an unattached node");
                }
                n7lVar = gndVar.b.f;
                bvhVarY0 = ln1.y0(gndVar);
                loop15: while (true) {
                    if (bvhVarY0 != null) {
                        obj = null;
                        break;
                    }
                    if ((((n7l) bvhVarY0.G.g).e & 8192) != 0) {
                        while (n7lVar != null) {
                            if ((n7lVar.d & 8192) != 0) {
                                n7lVarT0 = n7lVar;
                                cilVar = null;
                                while (n7lVarT0 != null) {
                                    if (n7lVarT0 instanceof ohh) {
                                        obj = n7lVarT0;
                                        break loop15;
                                    }
                                    if ((n7lVarT0.d & 8192) == 0 && (n7lVarT0 instanceof du8)) {
                                        n7l n7lVar6 = ((du8) n7lVarT0).q;
                                        int i2 = 0;
                                        n7lVarT0 = n7lVarT0;
                                        cilVar = cilVar;
                                        while (n7lVar6 != null) {
                                            if ((n7lVar6.d & 8192) != 0) {
                                                i2++;
                                                cilVar = cilVar;
                                                if (i2 == 1) {
                                                    Unit unit = Unit.a;
                                                    n7lVarT0 = n7lVar6;
                                                } else {
                                                    if (cilVar == null) {
                                                        cilVar = new cil(new n7l[16]);
                                                    }
                                                    if (n7lVarT0 != null) {
                                                        cilVar.c(n7lVarT0);
                                                        n7lVarT0 = null;
                                                    }
                                                    cilVar.c(n7lVar6);
                                                }
                                            }
                                            n7lVar6 = n7lVar6.g;
                                            n7lVarT0 = n7lVarT0;
                                            cilVar = cilVar;
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    n7lVarT0 = ln1.t0(cilVar);
                                }
                            }
                            n7lVar = n7lVar.f;
                        }
                    }
                    bvhVarY0 = bvhVarY0.w();
                    n7lVar = (bvhVarY0 != null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
                }
                obj2 = (ohh) obj;
                if (obj2 != null) {
                    n7lVar2 = ((n7l) obj2).b;
                } else {
                    n7lVar2 = null;
                }
            } else {
                if (!gndVarA.b.o) {
                    gmg.b("visitAncestors called on an unattached node");
                }
                n7lVar3 = gndVarA.b;
                bvhVarY1 = ln1.y0(gndVarA);
                loop11: while (true) {
                    if (bvhVarY1 != null) {
                        obj3 = null;
                        break;
                    }
                    if ((((n7l) bvhVarY1.G.g).e & 8192) != 0) {
                        while (n7lVar3 != null) {
                            if ((n7lVar3.d & 8192) != 0) {
                                cilVar2 = null;
                                n7lVarT1 = n7lVar3;
                                while (n7lVarT1 != null) {
                                    if (n7lVarT1 instanceof ohh) {
                                        obj3 = n7lVarT1;
                                        break loop11;
                                    }
                                    if ((n7lVarT1.d & 8192) == 0 && (n7lVarT1 instanceof du8)) {
                                        n7l n7lVar7 = ((du8) n7lVarT1).q;
                                        int i3 = 0;
                                        n7lVarT1 = n7lVarT1;
                                        cilVar2 = cilVar2;
                                        while (n7lVar7 != null) {
                                            if ((n7lVar7.d & 8192) != 0) {
                                                i3++;
                                                cilVar2 = cilVar2;
                                                if (i3 == 1) {
                                                    Unit unit2 = Unit.a;
                                                    n7lVarT1 = n7lVar7;
                                                } else {
                                                    if (cilVar2 == null) {
                                                        cilVar2 = new cil(new n7l[16]);
                                                    }
                                                    if (n7lVarT1 != null) {
                                                        cilVar2.c(n7lVarT1);
                                                        n7lVarT1 = null;
                                                    }
                                                    cilVar2.c(n7lVar7);
                                                }
                                            }
                                            n7lVar7 = n7lVar7.g;
                                            n7lVarT1 = n7lVarT1;
                                            cilVar2 = cilVar2;
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    n7lVarT1 = ln1.t0(cilVar2);
                                }
                            }
                            n7lVar3 = n7lVar3.f;
                        }
                    }
                    bvhVarY1 = bvhVarY1.w();
                    n7lVar3 = (bvhVarY1 != null || (xs2Var2 = bvhVarY1.G) == null) ? null : (h9y) xs2Var2.f;
                }
                obj4 = (ohh) obj3;
                if (obj4 != null) {
                    n7lVar2 = ((n7l) obj4).b;
                } else {
                    if (!gndVar.b.o) {
                        gmg.b("visitAncestors called on an unattached node");
                    }
                    n7lVar = gndVar.b.f;
                    bvhVarY0 = ln1.y0(gndVar);
                    loop15: while (true) {
                        if (bvhVarY0 != null) {
                            obj = null;
                            break;
                        }
                        if ((((n7l) bvhVarY0.G.g).e & 8192) != 0) {
                            while (n7lVar != null) {
                                if ((n7lVar.d & 8192) != 0) {
                                    n7lVarT0 = n7lVar;
                                    cilVar = null;
                                    while (n7lVarT0 != null) {
                                        if (n7lVarT0 instanceof ohh) {
                                            obj = n7lVarT0;
                                            break loop15;
                                        }
                                        if ((n7lVarT0.d & 8192) == 0) {
                                        }
                                        n7lVarT0 = ln1.t0(cilVar);
                                    }
                                }
                                n7lVar = n7lVar.f;
                            }
                        }
                        bvhVarY0 = bvhVarY0.w();
                        if (bvhVarY0 != null) {
                        }
                    }
                    obj2 = (ohh) obj;
                    if (obj2 != null) {
                        n7lVar2 = ((n7l) obj2).b;
                    } else {
                        n7lVar2 = null;
                    }
                }
            }
            if (n7lVar2 != null) {
                if (!n7lVar2.b.o) {
                    gmg.b("visitAncestors called on an unattached node");
                }
                n7l n7lVar8 = n7lVar2.b.f;
                bvh bvhVarY2 = ln1.y0(n7lVar2);
                ArrayList arrayList = null;
                while (bvhVarY2 != null) {
                    if ((((n7l) bvhVarY2.G.g).e & 8192) != 0) {
                        while (n7lVar8 != null) {
                            if ((n7lVar8.d & 8192) != 0) {
                                n7l n7lVarT2 = n7lVar8;
                                cil cilVar3 = null;
                                while (n7lVarT2 != null) {
                                    if (n7lVarT2 instanceof ohh) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(n7lVarT2);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (n7lVarT2.d & 8192) != 0 && (n7lVarT2 instanceof du8)) {
                                        int i4 = 0;
                                        for (n7l n7lVar9 = ((du8) n7lVarT2).q; n7lVar9 != null; n7lVar9 = n7lVar9.g) {
                                            if ((n7lVar9.d & 8192) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    Unit unit3 = Unit.a;
                                                    n7lVarT2 = n7lVar9;
                                                } else {
                                                    if (cilVar3 == null) {
                                                        cilVar3 = new cil(new n7l[16]);
                                                    }
                                                    if (n7lVarT2 != null) {
                                                        cilVar3.c(n7lVarT2);
                                                        n7lVarT2 = null;
                                                    }
                                                    cilVar3.c(n7lVar9);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    n7lVarT2 = ln1.t0(cilVar3);
                                }
                            }
                            n7lVar8 = n7lVar8.f;
                        }
                    }
                    bvhVarY2 = bvhVarY2.w();
                    n7lVar8 = (bvhVarY2 == null || (xs2Var3 = bvhVarY2.G) == null) ? null : (h9y) xs2Var3.f;
                }
                if (arrayList != null) {
                    int size = arrayList.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i5 = size - 1;
                            if (((ohh) arrayList.get(size)).X(keyEvent)) {
                                Trace.endSection();
                                return true;
                            }
                            if (i5 < 0) {
                                break;
                            }
                            size = i5;
                        }
                    }
                    Unit unit4 = Unit.a;
                }
                ?? T0 = n7lVar2.b;
                ?? cilVar4 = 0;
                while (T0 != 0) {
                    if (T0 instanceof ohh) {
                        if (((ohh) T0).X(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((T0.d & 8192) != 0 && (T0 instanceof du8)) {
                        n7l n7lVar10 = ((du8) T0).q;
                        int i6 = 0;
                        cilVar4 = cilVar4;
                        T0 = T0;
                        while (n7lVar10 != null) {
                            if ((n7lVar10.d & 8192) != 0) {
                                i6++;
                                cilVar4 = cilVar4;
                                if (i6 == 1) {
                                    Unit unit5 = Unit.a;
                                    T0 = n7lVar10;
                                } else {
                                    if (cilVar4 == 0) {
                                        cilVar4 = new cil(new n7l[16]);
                                    }
                                    if (T0 != 0) {
                                        cilVar4.c(T0);
                                        T0 = 0;
                                    }
                                    cilVar4.c(n7lVar10);
                                }
                            }
                            n7lVar10 = n7lVar10.g;
                            cilVar4 = cilVar4;
                            T0 = T0;
                        }
                        if (i6 == 1) {
                        }
                    }
                    T0 = ln1.t0(cilVar4);
                }
                if (((Boolean) function0.invoke()).booleanValue()) {
                    Trace.endSection();
                    return true;
                }
                ?? T1 = n7lVar2.b;
                ?? cilVar5 = 0;
                while (T1 != 0) {
                    if (T1 instanceof ohh) {
                        if (((ohh) T1).i0(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((T1.d & 8192) != 0 && (T1 instanceof du8)) {
                        n7l n7lVar11 = ((du8) T1).q;
                        int i7 = 0;
                        T1 = T1;
                        cilVar5 = cilVar5;
                        while (n7lVar11 != null) {
                            if ((n7lVar11.d & 8192) != 0) {
                                i7++;
                                cilVar5 = cilVar5;
                                if (i7 == 1) {
                                    Unit unit6 = Unit.a;
                                    T1 = n7lVar11;
                                } else {
                                    if (cilVar5 == 0) {
                                        cilVar5 = new cil(new n7l[16]);
                                    }
                                    if (T1 != 0) {
                                        cilVar5.c(T1);
                                        T1 = 0;
                                    }
                                    cilVar5.c(n7lVar11);
                                }
                            }
                            n7lVar11 = n7lVar11.g;
                            T1 = T1;
                            cilVar5 = cilVar5;
                        }
                        if (i7 == 1) {
                        }
                    }
                    T1 = ln1.t0(cilVar5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        if (((ohh) arrayList.get(i8)).i0(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    }
                    Unit unit7 = Unit.a;
                }
                Unit unit8 = Unit.a;
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final Boolean f(int i, zis zisVar, Function1 function1) {
        gnd gndVar;
        xs2 xs2Var;
        gnd gndVar2 = this.c;
        gnd gndVarA = yg8.A(gndVar2);
        byte b = 5;
        a41 a41Var = this.b;
        boolean zBooleanValue = false;
        if (gndVarA != null) {
            huh layoutDirection = a41Var.getLayoutDirection();
            rmd rmdVarE1 = gndVarA.e1();
            vmd vmdVar = rmdVarE1.h;
            vmd vmdVar2 = rmdVarE1.i;
            if (i == 1) {
                vmdVar = rmdVarE1.b;
            } else if (i == 2) {
                vmdVar = rmdVarE1.c;
            } else if (i == 5) {
                vmdVar = rmdVarE1.d;
            } else if (i == 6) {
                vmdVar = rmdVarE1.e;
            } else if (i == 3) {
                int i2 = knd.a[layoutDirection.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        k530.a();
                        return null;
                    }
                    vmdVar = vmdVar2;
                }
                if (vmdVar == vmd.b) {
                    vmdVar = null;
                }
                if (vmdVar == null) {
                    vmdVar = rmdVarE1.f;
                }
            } else if (i == 4) {
                int i3 = knd.a[layoutDirection.ordinal()];
                if (i3 == 1) {
                    vmdVar = vmdVar2;
                } else if (i3 != 2) {
                    k530.a();
                    return null;
                }
                if (vmdVar == vmd.b) {
                    vmdVar = null;
                }
                if (vmdVar == null) {
                    vmdVar = rmdVarE1.g;
                }
            } else {
                if (i != 7 && i != 8) {
                    k530.f("invalid FocusDirection");
                    return null;
                }
                o64 o64Var = new o64(i);
                omd omdVar = (omd) ((a41) ln1.z0(gndVarA)).getFocusOwner();
                gnd gndVarG = omdVar.g();
                if (i == 7) {
                    rmdVarE1.j.invoke(o64Var);
                } else {
                    rmdVarE1.k.invoke(o64Var);
                }
                vmdVar = o64Var.a() ? vmd.c : gndVarG != omdVar.g() ? vmd.d : vmd.b;
            }
            vmd vmdVar3 = vmd.c;
            if (!Intrinsics.f(vmdVar, vmdVar3)) {
                if (Intrinsics.f(vmdVar, vmd.d)) {
                    gnd gndVarA2 = yg8.A(gndVar2);
                    if (gndVarA2 != null) {
                        return (Boolean) function1.invoke(gndVarA2);
                    }
                } else {
                    vmd vmdVar4 = vmd.b;
                    if (!Intrinsics.f(vmdVar, vmdVar4)) {
                        if (vmdVar == vmdVar4) {
                            k530.f("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        if (vmdVar == vmdVar3) {
                            k530.f("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        cil cilVar = vmdVar.a;
                        int i4 = cilVar.d;
                        if (i4 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        } else {
                            Object[] objArr = cilVar.b;
                            boolean z = false;
                            for (int i5 = 0; i5 < i4; i5++) {
                                Object obj = (xmd) objArr[i5];
                                if (!((n7l) obj).b.o) {
                                    gmg.b("visitChildren called on an unattached node");
                                }
                                cil cilVar2 = new cil(new n7l[16]);
                                n7l n7lVar = ((n7l) obj).b;
                                n7l n7lVar2 = n7lVar.g;
                                if (n7lVar2 == null) {
                                    ln1.g(cilVar2, n7lVar);
                                } else {
                                    cilVar2.c(n7lVar2);
                                }
                                while (true) {
                                    int i6 = cilVar2.d;
                                    if (i6 == 0) {
                                        break;
                                    }
                                    n7l n7lVarT0 = (n7l) cilVar2.n(i6 - 1);
                                    if ((n7lVarT0.e & 1024) == 0) {
                                        ln1.g(cilVar2, n7lVarT0);
                                    } else {
                                        while (n7lVarT0 != null) {
                                            if ((n7lVarT0.d & 1024) != 0) {
                                                cil cilVar3 = null;
                                                while (n7lVarT0 != null) {
                                                    if (n7lVarT0 instanceof gnd) {
                                                        if (((Boolean) function1.invoke((gnd) n7lVarT0)).booleanValue()) {
                                                            z = true;
                                                            break;
                                                        }
                                                    } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                                        int i7 = 0;
                                                        for (n7l n7lVar3 = ((du8) n7lVarT0).q; n7lVar3 != null; n7lVar3 = n7lVar3.g) {
                                                            if ((n7lVar3.d & 1024) != 0) {
                                                                i7++;
                                                                if (i7 == 1) {
                                                                    n7lVarT0 = n7lVar3;
                                                                } else {
                                                                    if (cilVar3 == null) {
                                                                        cilVar3 = new cil(new n7l[16]);
                                                                    }
                                                                    if (n7lVarT0 != null) {
                                                                        cilVar3.c(n7lVarT0);
                                                                        n7lVarT0 = null;
                                                                    }
                                                                    cilVar3.c(n7lVar3);
                                                                }
                                                            }
                                                        }
                                                        if (i7 == 1) {
                                                        }
                                                    }
                                                    n7lVarT0 = ln1.t0(cilVar3);
                                                }
                                                break;
                                            }
                                            n7lVarT0 = n7lVarT0.g;
                                        }
                                    }
                                }
                            }
                            zBooleanValue = z;
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                }
            }
            return null;
        }
        gndVarA = null;
        huh layoutDirection2 = a41Var.getLayoutDirection();
        cc1 cc1Var = new cc1(gndVarA, this, function1, b);
        if (i == 1 || i == 2) {
            return Boolean.valueOf(r2j.N(gndVar2, i, cc1Var));
        }
        if (i != 3) {
            int i8 = 4;
            if (i != 4 && i != 5 && i != 6) {
                if (i == 7) {
                    int i9 = knd.a[layoutDirection2.ordinal()];
                    if (i9 != 1) {
                        if (i9 != 2) {
                            k530.a();
                            return null;
                        }
                        i8 = 3;
                    }
                    gnd gndVarA3 = yg8.A(gndVar2);
                    if (gndVarA3 != null) {
                        return szi.d0(i8, cc1Var, gndVarA3, zisVar);
                    }
                    return null;
                }
                if (i != 8) {
                    bwm.v(sld.a(i), "Focus search invoked with invalid FocusDirection ");
                    return null;
                }
                gnd gndVarA4 = yg8.A(gndVar2);
                if (gndVarA4 == null) {
                    gndVar = null;
                    break;
                }
                if (!gndVarA4.b.o) {
                    gmg.b("visitAncestors called on an unattached node");
                }
                n7l n7lVar4 = gndVarA4.b.f;
                bvh bvhVarY0 = ln1.y0(gndVarA4);
                loop5: while (true) {
                    if (bvhVarY0 == null) {
                        gndVar = null;
                        break;
                    }
                    if ((((n7l) bvhVarY0.G.g).e & 1024) != 0) {
                        while (n7lVar4 != null) {
                            if ((n7lVar4.d & 1024) != 0) {
                                n7l n7lVarT1 = n7lVar4;
                                cil cilVar4 = null;
                                while (n7lVarT1 != null) {
                                    if (n7lVarT1 instanceof gnd) {
                                        gnd gndVar3 = (gnd) n7lVarT1;
                                        if (gndVar3.e1().a) {
                                            gndVar = gndVar3;
                                            break loop5;
                                        }
                                    } else if ((n7lVarT1.d & 1024) != 0 && (n7lVarT1 instanceof du8)) {
                                        int i10 = 0;
                                        for (n7l n7lVar5 = ((du8) n7lVarT1).q; n7lVar5 != null; n7lVar5 = n7lVar5.g) {
                                            if ((n7lVar5.d & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    n7lVarT1 = n7lVar5;
                                                } else {
                                                    if (cilVar4 == null) {
                                                        cilVar4 = new cil(new n7l[16]);
                                                    }
                                                    if (n7lVarT1 != null) {
                                                        cilVar4.c(n7lVarT1);
                                                        n7lVarT1 = null;
                                                    }
                                                    cilVar4.c(n7lVar5);
                                                }
                                            }
                                        }
                                        if (i10 != 1) {
                                            n7lVarT1 = ln1.t0(cilVar4);
                                        }
                                    }
                                    n7lVarT1 = ln1.t0(cilVar4);
                                }
                            }
                            n7lVar4 = n7lVar4.f;
                        }
                    }
                    bvhVarY0 = bvhVarY0.w();
                    n7lVar4 = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
                }
                if (gndVar != null && gndVar != gndVar2) {
                    zBooleanValue = ((Boolean) cc1Var.invoke(gndVar)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            }
        }
        return szi.d0(i, cc1Var, gndVar2, zisVar);
    }

    public final gnd g() {
        gnd gndVar = this.h;
        if (gndVar == null || !gndVar.o) {
            return null;
        }
        return gndVar;
    }

    public final boolean h(int i, boolean z) {
        gnd gndVarG = g();
        a41 a41Var = this.a;
        if (gndVarG == null || !gndVarG.p || !a41Var.v(i)) {
            els elsVar = new els();
            elsVar.b = Boolean.FALSE;
            gnd gndVarG2 = g();
            Boolean boolF = f(i, a41Var.getEmbeddedViewFocusRect(), new nmd(elsVar, i));
            if (!Intrinsics.f(boolF, Boolean.TRUE) || gndVarG2 == g()) {
                if (boolF != null && elsVar.b != null) {
                    if (!boolF.booleanValue() || !((Boolean) elsVar.b).booleanValue()) {
                        if (fos.D(i) && z && c(i, false, false)) {
                            Boolean boolF2 = f(i, null, new t31(i, (byte) 3));
                            if (boolF2 != null ? boolF2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean i(int i) {
        if (!c(i, false, false)) {
            return false;
        }
        Boolean boolF = f(i, null, new t31(i, (byte) 2));
        boolean zBooleanValue = boolF != null ? boolF.booleanValue() : false;
        if (!zBooleanValue) {
            d();
        }
        return zBooleanValue;
    }

    public final void j(gnd gndVar) {
        gnd gndVar2 = this.h;
        this.h = gndVar;
        ygl yglVar = this.g;
        Object[] objArr = yglVar.a;
        int i = yglVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((dmd) objArr[i2]).a(gndVar2, gndVar);
        }
    }
}
