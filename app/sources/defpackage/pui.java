package defpackage;

import ch.qos.logback.classic.Level;
import java.io.IOException;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pui {
    public static final d0r c = new d0r("live_share_notification_shown");
    public static final d0r d = new d0r("live_share_upsell_shown");
    public static final d0r e = new d0r("live_share_creation_date");
    public final k98 a;
    public final ofy b;

    public pui(k98 k98Var, ofy ofyVar) {
        k98Var.getClass();
        ofyVar.getClass();
        this.a = k98Var;
        this.b = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        bui buiVar;
        if (yk6Var instanceof bui) {
            buiVar = (bui) yk6Var;
            int i = buiVar.k;
            if ((i & Level.ALL_INT) != 0) {
                buiVar.k = i - Level.ALL_INT;
            } else {
                buiVar = new bui(this, yk6Var);
            }
        } else {
            buiVar = new bui(this, yk6Var);
        }
        Object objO = buiVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = buiVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objO);
                ycd data = this.a.getData();
                buiVar.h = str;
                buiVar.k = 1;
                objO = cn3.O(data, buiVar);
                if (objO == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = buiVar.h;
                hzg.W(objO);
            }
            ghl ghlVar = (ghl) objO;
            if (ghlVar != null) {
                d0r d0rVarX = eo1.x(str);
                LinkedHashMap linkedHashMap = new LinkedHashMap(ghlVar.a());
                if (new z340(false).u()) {
                    throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
                }
                o41.f(((Number) linkedHashMap.remove(d0rVarX)).longValue());
            }
        } catch (IOException unused) {
            tfj.k(this.b.a(), "LiveSharePreferencesRepository", "Error writing to datastore", null, null, null, 28);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        cui cuiVar;
        Boolean bool;
        if (yk6Var instanceof cui) {
            cuiVar = (cui) yk6Var;
            int i = cuiVar.k;
            if ((i & Level.ALL_INT) != 0) {
                cuiVar.k = i - Level.ALL_INT;
            } else {
                cuiVar = new cui(this, yk6Var);
            }
        } else {
            cuiVar = new cui(this, yk6Var);
        }
        Object objO = cuiVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cuiVar.k;
        if (i2 == 0) {
            hzg.W(objO);
            ycd data = this.a.getData();
            cuiVar.h = j;
            cuiVar.k = 1;
            objO = cn3.O(data, cuiVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = cuiVar.h;
            hzg.W(objO);
        }
        ghl ghlVar = (ghl) objO;
        return Boolean.valueOf((ghlVar == null || (bool = (Boolean) ghlVar.c(new d0r(d6e.i(j, "end_time_notification_shown_")))) == null) ? false : bool.booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, yk6 yk6Var) {
        dui duiVar;
        if (yk6Var instanceof dui) {
            duiVar = (dui) yk6Var;
            int i = duiVar.k;
            if ((i & Level.ALL_INT) != 0) {
                duiVar.k = i - Level.ALL_INT;
            } else {
                duiVar = new dui(this, yk6Var);
            }
        } else {
            duiVar = new dui(this, yk6Var);
        }
        Object objO = duiVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = duiVar.k;
        if (i2 == 0) {
            hzg.W(objO);
            ycd data = this.a.getData();
            duiVar.h = str;
            duiVar.k = 1;
            objO = cn3.O(data, duiVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = duiVar.h;
            hzg.W(objO);
        }
        ghl ghlVar = (ghl) objO;
        if (ghlVar != null) {
            return (Long) ghlVar.c(eo1.x(str));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, yk6 yk6Var) {
        eui euiVar;
        Boolean bool;
        if (yk6Var instanceof eui) {
            euiVar = (eui) yk6Var;
            int i = euiVar.k;
            if ((i & Level.ALL_INT) != 0) {
                euiVar.k = i - Level.ALL_INT;
            } else {
                euiVar = new eui(this, yk6Var);
            }
        } else {
            euiVar = new eui(this, yk6Var);
        }
        Object objO = euiVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = euiVar.k;
        if (i2 == 0) {
            hzg.W(objO);
            ycd data = this.a.getData();
            euiVar.h = j;
            euiVar.k = 1;
            objO = cn3.O(data, euiVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = euiVar.h;
            hzg.W(objO);
        }
        ghl ghlVar = (ghl) objO;
        return Boolean.valueOf((ghlVar == null || (bool = (Boolean) ghlVar.c(new d0r(d6e.i(j, "live_share_intro_shown")))) == null) ? false : bool.booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(yk6 yk6Var) {
        fui fuiVar;
        if (yk6Var instanceof fui) {
            fuiVar = (fui) yk6Var;
            int i = fuiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                fuiVar.j = i - Level.ALL_INT;
            } else {
                fuiVar = new fui(this, yk6Var);
            }
        } else {
            fuiVar = new fui(this, yk6Var);
        }
        Object objO = fuiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fuiVar.j;
        if (i2 == 0) {
            hzg.W(objO);
            ycd data = this.a.getData();
            fuiVar.j = 1;
            objO = cn3.O(data, fuiVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        ghl ghlVar = (ghl) objO;
        if (ghlVar != null) {
            return (String) ghlVar.c(e);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(yk6 yk6Var) {
        gui guiVar;
        Boolean bool;
        if (yk6Var instanceof gui) {
            guiVar = (gui) yk6Var;
            int i = guiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                guiVar.j = i - Level.ALL_INT;
            } else {
                guiVar = new gui(this, yk6Var);
            }
        } else {
            guiVar = new gui(this, yk6Var);
        }
        Object objO = guiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = guiVar.j;
        if (i2 == 0) {
            hzg.W(objO);
            ycd data = this.a.getData();
            guiVar.j = 1;
            objO = cn3.O(data, guiVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        ghl ghlVar = (ghl) objO;
        return Boolean.valueOf((ghlVar == null || (bool = (Boolean) ghlVar.c(c)) == null) ? false : bool.booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7 */
    public final Object g(long j, yk6 yk6Var, String str) {
        hui huiVar;
        if (yk6Var instanceof hui) {
            huiVar = (hui) yk6Var;
            int i = huiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                huiVar.j = i - Level.ALL_INT;
            } else {
                huiVar = new hui(this, yk6Var);
            }
        } else {
            huiVar = new hui(this, yk6Var);
        }
        Object obj = huiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = huiVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = this.a;
                b22 b22Var = new b22(str, j, null, (byte) 6);
                huiVar.j = 1;
                Object objX = jq6.x(k98Var, b22Var, huiVar);
                this = objX;
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (IOException unused) {
            tfj.k(this.b.a(), "LiveSharePreferencesRepository", "Error writing to datastore", null, null, null, 28);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(yk6 yk6Var) {
        iui iuiVar;
        if (yk6Var instanceof iui) {
            iuiVar = (iui) yk6Var;
            int i = iuiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                iuiVar.j = i - Level.ALL_INT;
            } else {
                iuiVar = new iui(this, yk6Var);
            }
        } else {
            iuiVar = new iui(this, yk6Var);
        }
        Object obj = iuiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = iuiVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            nm9 nm9Var = new nm9((byte) 19);
            iuiVar.j = 1;
            if (jq6.x(this.a, nm9Var, iuiVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final Object i(long j, yk6 yk6Var) {
        jui juiVar;
        if (yk6Var instanceof jui) {
            juiVar = (jui) yk6Var;
            int i = juiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                juiVar.j = i - Level.ALL_INT;
            } else {
                juiVar = new jui(this, yk6Var);
            }
        } else {
            juiVar = new jui(this, yk6Var);
        }
        Object obj = juiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = juiVar.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = this.a;
                kui kuiVar = new kui(j, continuation, (byte) 0);
                juiVar.j = 1;
                Object objX = jq6.x(k98Var, kuiVar, juiVar);
                this = objX;
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (IOException unused) {
            tfj.k(this.b.a(), "LiveSharePreferencesRepository", "Error writing to datastore", null, null, null, 28);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final Object j(long j, yk6 yk6Var) {
        lui luiVar;
        if (yk6Var instanceof lui) {
            luiVar = (lui) yk6Var;
            int i = luiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                luiVar.j = i - Level.ALL_INT;
            } else {
                luiVar = new lui(this, yk6Var);
            }
        } else {
            luiVar = new lui(this, yk6Var);
        }
        Object obj = luiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = luiVar.j;
        Continuation continuation = null;
        byte b = 1;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = this.a;
                kui kuiVar = new kui(j, continuation, b);
                luiVar.j = 1;
                Object objX = jq6.x(k98Var, kuiVar, luiVar);
                this = objX;
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (IOException unused) {
            tfj.k(this.b.a(), "LiveSharePreferencesRepository", "Error writing to datastore", null, null, null, 28);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final Object k(String str, yk6 yk6Var) {
        mui muiVar;
        if (yk6Var instanceof mui) {
            muiVar = (mui) yk6Var;
            int i = muiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                muiVar.j = i - Level.ALL_INT;
            } else {
                muiVar = new mui(this, yk6Var);
            }
        } else {
            muiVar = new mui(this, yk6Var);
        }
        Object obj = muiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = muiVar.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = this.a;
                nui nuiVar = new nui(str, continuation, (byte) 0);
                muiVar.j = 1;
                Object objX = jq6.x(k98Var, nuiVar, muiVar);
                this = objX;
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (IOException unused) {
            tfj.k(this.b.a(), "LiveSharePreferencesRepository", "Error writing to datastore", null, null, null, 28);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final Object l(yk6 yk6Var) {
        oui ouiVar;
        if (yk6Var instanceof oui) {
            ouiVar = (oui) yk6Var;
            int i = ouiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ouiVar.j = i - Level.ALL_INT;
            } else {
                ouiVar = new oui(this, yk6Var);
            }
        } else {
            ouiVar = new oui(this, yk6Var);
        }
        Object obj = ouiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ouiVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = this.a;
                nm9 nm9Var = new nm9((byte) 20);
                ouiVar.j = 1;
                Object objX = jq6.x(k98Var, nm9Var, ouiVar);
                this = objX;
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (IOException unused) {
            tfj.k(this.b.a(), "LiveSharePreferencesRepository", "Error writing to datastore", null, null, null, 28);
        }
        return Unit.a;
    }
}
