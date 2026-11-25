package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class mgz implements Serializable {
    List<ggz> activities;
    private List<ggz> attributes;
    List<ggz> conditionOptions;
    List<ggz> features;
    List<ggz> obstacles;

    public mgz(List<ggz> list) {
        this.attributes = list;
    }

    private List<ggz> filterSet(List<ggz> list, ggz.b bVar) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (ggz ggzVar : list) {
                if (ggzVar != null && ggzVar.getAttributeType() == bVar) {
                    arrayList.add(ggzVar);
                }
            }
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        List<ggz> list = this.attributes;
        List<ggz> list2 = ((mgz) obj).attributes;
        if (list == null) {
            if (list2 != null) {
                return false;
            }
        } else if (!list.equals(list2)) {
            return false;
        }
        return true;
    }

    public List<ggz> getActivities() {
        List<ggz> list = this.activities;
        if (list != null) {
            return list;
        }
        List<ggz> listFilterSet = filterSet(this.attributes, ggz.b.Activity);
        this.activities = listFilterSet;
        return listFilterSet;
    }

    public List<ggz> getAllAttributes() {
        if (this.attributes == null) {
            this.attributes = new ArrayList();
            List<ggz> list = this.activities;
            if (list != null) {
                for (ggz ggzVar : list) {
                    if (ggzVar.getAttributeType() == null) {
                        ggzVar.setAttributeType(ggz.b.Activity);
                    }
                }
                this.attributes.addAll(this.activities);
            }
            List<ggz> list2 = this.features;
            if (list2 != null) {
                for (ggz ggzVar2 : list2) {
                    if (ggzVar2.getAttributeType() == null) {
                        ggzVar2.setAttributeType(ggz.b.Feature);
                    }
                }
                this.attributes.addAll(this.features);
            }
            List<ggz> list3 = this.obstacles;
            if (list3 != null) {
                for (ggz ggzVar3 : list3) {
                    if (ggzVar3.getAttributeType() == null) {
                        ggzVar3.setAttributeType(ggz.b.Obstacle);
                    }
                }
                this.attributes.addAll(this.obstacles);
            }
            List<ggz> list4 = this.conditionOptions;
            if (list4 != null) {
                for (ggz ggzVar4 : list4) {
                    if (ggzVar4.getAttributeType() == null) {
                        ggzVar4.setAttributeType(ggz.b.ConditionOption);
                    }
                }
                this.attributes.addAll(this.conditionOptions);
            }
        }
        return this.attributes;
    }

    public List<ggz> getFeatures() {
        List<ggz> list = this.features;
        if (list != null) {
            return list;
        }
        List<ggz> listFilterSet = filterSet(this.attributes, ggz.b.Feature);
        this.features = listFilterSet;
        return listFilterSet;
    }

    public List<ggz> getObstacles() {
        List<ggz> list = this.obstacles;
        if (list != null) {
            return list;
        }
        List<ggz> listFilterSet = filterSet(this.attributes, ggz.b.Obstacle);
        this.obstacles = listFilterSet;
        return listFilterSet;
    }

    public int hashCode() {
        List<ggz> list = this.attributes;
        return 31 + (list == null ? 0 : list.hashCode());
    }

    public void setActivities(List<ggz> list) {
        this.attributes = null;
        this.activities = list;
    }

    public void setFeatures(List<ggz> list) {
        this.attributes = null;
        this.features = list;
    }

    public String toString() {
        return u.l("]", new StringBuilder("TrailAttributes [attributes="), this.attributes);
    }

    public mgz() {
    }
}
