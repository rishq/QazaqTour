package defpackage;

import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import com.bumptech.glide.Registry$MissingComponentException;
import com.bumptech.glide.load.engine.GlideException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sh8 {
    public final Class a;
    public final List b;
    public final abt c;
    public final rvq d;
    public final String e;

    public sh8(Class cls, Class cls2, Class cls3, List list, abt abtVar, rvq rvqVar) {
        this.a = cls;
        this.b = list;
        this.c = abtVar;
        this.d = rvqVar;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    public final iat a(int i, int i2, x88 x88Var, bbo bboVar, i550 i550Var) {
        iat iatVarA;
        po00 po00Var;
        oaa oaaVarK;
        rat ratVarA;
        iat iatVar;
        boolean z;
        boolean z2;
        Object b78Var;
        rvq rvqVar = this.d;
        Object objAcquire = rvqVar.acquire();
        mcj.I(objAcquire, "Argument must not be null");
        List list = (List) objAcquire;
        try {
            iat iatVarB = b(x88Var, i, i2, bboVar, list);
            rvqVar.a(list);
            rh8 rh8Var = (rh8) i550Var.d;
            c98 c98Var = (c98) i550Var.c;
            nh8 nh8Var = rh8Var.b;
            Class<?> cls = iatVarB.get().getClass();
            if (c98Var != c98.RESOURCE_DISK_CACHE) {
                po00 po00VarE = nh8Var.e(cls);
                po00Var = po00VarE;
                iatVarA = po00VarE.a(rh8Var.i, iatVarB, rh8Var.m, rh8Var.n);
            } else {
                iatVarA = iatVarB;
                po00Var = null;
            }
            if (!iatVarB.equals(iatVarA)) {
                iatVarB.c();
            }
            if (nh8Var.c.a().d.a(iatVarA.d()) != null) {
                ratVarA = nh8Var.c.a().d.a(iatVarA.d());
                if (ratVarA == null) {
                    final Class clsD = iatVarA.d();
                    throw new Registry$MissingComponentException(clsD) { // from class: com.bumptech.glide.Registry$NoResultEncoderAvailableException
                        {
                            super("Failed to find result encoder for resource class: " + clsD + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
                        }
                    };
                }
                oaaVarK = ratVarA.k(rh8Var.p);
            } else {
                oaaVarK = oaa.NONE;
                ratVarA = null;
            }
            wgh wghVar = rh8Var.x;
            ArrayList arrayListB = nh8Var.b();
            int size = arrayListB.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    iatVar = null;
                    z = false;
                    break;
                }
                iatVar = null;
                if (((s6l) arrayListB.get(i3)).a.equals(wghVar)) {
                    z = true;
                    break;
                }
                i3++;
            }
            switch (rh8Var.o.a) {
                case 0:
                    if (c98Var == c98.RESOURCE_DISK_CACHE || c98Var == c98.MEMORY_CACHE) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    break;
                case 1:
                case 2:
                    z2 = false;
                    break;
                default:
                    if (((!z && c98Var == c98.DATA_DISK_CACHE) || c98Var == c98.LOCAL) && oaaVarK == oaa.TRANSFORMED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    break;
            }
            if (z2) {
                if (ratVarA == null) {
                    final Class<?> cls2 = iatVarA.get().getClass();
                    throw new Registry$MissingComponentException(cls2) { // from class: com.bumptech.glide.Registry$NoResultEncoderAvailableException
                        {
                            super("Failed to find result encoder for resource class: " + cls2 + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
                        }
                    };
                }
                int i4 = oh8.c[oaaVarK.ordinal()];
                if (i4 == 1) {
                    b78Var = new b78(rh8Var.x, rh8Var.j);
                } else {
                    if (i4 != 2) {
                        i1f.i(oaaVarK, "Unknown strategy: ");
                        return iatVar;
                    }
                    b78Var = new lat(nh8Var.c.a, rh8Var.x, rh8Var.j, rh8Var.m, rh8Var.n, po00Var, cls, rh8Var.p);
                }
                ocj ocjVar = (ocj) ocj.f.acquire();
                ocjVar.e = false;
                ocjVar.d = 1;
                ocjVar.c = iatVarA;
                mq50 mq50Var = rh8Var.g;
                mq50Var.c = b78Var;
                mq50Var.d = ratVarA;
                mq50Var.e = ocjVar;
                iatVarA = ocjVar;
            }
            return this.c.g(iatVarA, bboVar);
        } catch (Throwable th) {
            rvqVar.a(list);
            throw th;
        }
    }

    public final iat b(x88 x88Var, int i, int i2, bbo bboVar, List list) throws GlideException {
        List list2 = this.b;
        int size = list2.size();
        iat iatVarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            oat oatVar = (oat) list2.get(i3);
            try {
                if (oatVar.a(x88Var.a(), bboVar)) {
                    iatVarB = oatVar.b(x88Var.a(), i, i2, bboVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + oatVar, e);
                }
                list.add(e);
            }
            if (iatVarB != null) {
                break;
            }
        }
        if (iatVarB != null) {
            return iatVarB;
        }
        throw new GlideException(this.e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + CoreConstants.CURLY_RIGHT;
    }
}
