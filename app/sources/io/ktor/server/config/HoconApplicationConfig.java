package io.ktor.server.config;

import com.typesafe.config.ConfigException;
import defpackage.d6e;
import defpackage.e2;
import defpackage.gt5;
import defpackage.ht5;
import defpackage.i2;
import defpackage.jz4;
import defpackage.kq5;
import defpackage.ms5;
import defpackage.nqp;
import defpackage.ur5;
import defpackage.urp;
import defpackage.wbw;
import defpackage.zi3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0003\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0019"}, d2 = {"Lio/ktor/server/config/HoconApplicationConfig;", "Lio/ktor/server/config/ApplicationConfig;", "Lkq5;", "config", "<init>", "(Lkq5;)V", "", "path", "Lio/ktor/server/config/ApplicationConfigValue;", "property", "(Ljava/lang/String;)Lio/ktor/server/config/ApplicationConfigValue;", "propertyOrNull", "", "configList", "(Ljava/lang/String;)Ljava/util/List;", "(Ljava/lang/String;)Lio/ktor/server/config/ApplicationConfig;", "", "keys", "()Ljava/util/Set;", "", "", "toMap", "()Ljava/util/Map;", "Lkq5;", "HoconApplicationConfigValue", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class HoconApplicationConfig implements ApplicationConfig {
    private final kq5 config;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Lio/ktor/server/config/HoconApplicationConfig$HoconApplicationConfigValue;", "Lio/ktor/server/config/ApplicationConfigValue;", "Lkq5;", "config", "", "path", "<init>", "(Lkq5;Ljava/lang/String;)V", "getString", "()Ljava/lang/String;", "", "getList", "()Ljava/util/List;", "Lkq5;", "getConfig", "()Lkq5;", "Ljava/lang/String;", "getPath", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class HoconApplicationConfigValue implements ApplicationConfigValue {
        private final kq5 config;
        private final String path;

        public HoconApplicationConfigValue(kq5 kq5Var, String str) {
            kq5Var.getClass();
            str.getClass();
            this.config = kq5Var;
            this.path = str;
        }

        public final kq5 getConfig() {
            return this.config;
        }

        @Override // io.ktor.server.config.ApplicationConfigValue
        public List<String> getList() {
            return ((wbw) this.config).e(this.path);
        }

        public final String getPath() {
            return this.path;
        }

        @Override // io.ktor.server.config.ApplicationConfigValue
        public String getString() {
            kq5 kq5Var = this.config;
            String str = this.path;
            wbw wbwVar = (wbw) kq5Var;
            wbwVar.getClass();
            ht5 ht5Var = ht5.STRING;
            nqp nqpVarC = urp.c(str);
            i2 i2VarB = wbw.b(wbwVar.b, nqpVarC, ht5Var, nqpVarC);
            wbw.i(i2VarB, ht5Var, nqpVarC);
            String str2 = (String) i2VarB.d();
            str2.getClass();
            return str2;
        }
    }

    public HoconApplicationConfig(kq5 kq5Var) {
        kq5Var.getClass();
        this.config = kq5Var;
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public ApplicationConfig config(String path) {
        path.getClass();
        wbw wbwVar = (wbw) this.config;
        ht5 ht5Var = ht5.OBJECT;
        wbwVar.getClass();
        nqp nqpVarC = urp.c(path);
        i2 i2VarB = wbw.b(wbwVar.b, nqpVarC, ht5Var, nqpVarC);
        wbw.i(i2VarB, ht5Var, nqpVarC);
        return new HoconApplicationConfig(((e2) i2VarB).c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.server.config.ApplicationConfig
    public List<ApplicationConfig> configList(String path) {
        path.getClass();
        wbw wbwVar = (wbw) this.config;
        wbwVar.getClass();
        ht5 ht5Var = ht5.OBJECT;
        ArrayList arrayList = new ArrayList();
        ht5 ht5Var2 = ht5.LIST;
        nqp nqpVarC = urp.c(path);
        i2 i2VarB = wbw.b(wbwVar.b, nqpVarC, ht5Var2, nqpVarC);
        wbw.i(i2VarB, ht5Var2, nqpVarC);
        Iterator it = ((ur5) i2VarB).iterator();
        while (it.hasNext()) {
            i2 i2VarV = (i2) ((gt5) it.next());
            if (ht5Var != null) {
                i2VarV = zi3.V(i2VarV, ht5Var);
            }
            if (i2VarV.l() != ht5Var) {
                throw new ConfigException.WrongType(i2VarV.b, path, "list of " + ht5Var.name(), "list of " + i2VarV.l().name());
            }
            arrayList.add(i2VarV);
        }
        ArrayList<kq5> arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((e2) ((ms5) it2.next())).c);
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        for (kq5 kq5Var : arrayList2) {
            kq5Var.getClass();
            arrayList3.add(new HoconApplicationConfig(kq5Var));
        }
        return arrayList3;
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public Set<String> keys() {
        wbw wbwVar = (wbw) this.config;
        wbwVar.getClass();
        HashSet hashSet = new HashSet();
        wbw.c(hashSet, null, wbwVar.b);
        ArrayList arrayList = new ArrayList(jz4.q(10, hashSet));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        return CollectionsKt.Q0(arrayList);
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public ApplicationConfigValue property(String path) throws ApplicationConfigurationException {
        path.getClass();
        if (((wbw) this.config).g(path)) {
            return new HoconApplicationConfigValue(this.config, path);
        }
        throw new ApplicationConfigurationException(d6e.B("Property ", path, " not found."));
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public ApplicationConfigValue propertyOrNull(String path) {
        path.getClass();
        if (((wbw) this.config).g(path)) {
            return new HoconApplicationConfigValue(this.config, path);
        }
        return null;
    }

    @Override // io.ktor.server.config.ApplicationConfig
    public Map<String, Object> toMap() {
        Map<String, Object> mapD = ((wbw) this.config).b.d();
        mapD.getClass();
        return mapD;
    }
}
