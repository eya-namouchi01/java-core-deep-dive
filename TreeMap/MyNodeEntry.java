package tree_maps;

import java.util.*;

public class MyNodeEntry<K extends Comparable<K>,V> extends MyEntry<K,V> {
	MyNodeEntry<K,V> left = null;
	MyNodeEntry<K,V> right = null;
	MyNodeEntry<K,V> parent;
	
	public MyNodeEntry(K key, V value, MyNodeEntry<K,V> parent) {
		super(key,value);
		this.parent=parent;
	}
	
	// écriture récursive de la méthode auxiliaire
	// appelée dans toString() de MyTreeMap
	
	public String toStringRec(String decalage) {
		String res = decalage+this.key.toString()+"\n";
		if (this.left != null)
				res += this.left.toStringRec(decalage+"  ");
		else res+= decalage+"  "+"."+"\n";
		if (this.right != null)
				res += this.right.toStringRec(decalage+"  ");
		else res+= decalage+"  "+"."+"\n";
		return res;
	}
	
	// méthodes demandées
	
	// écriture récursive de la méthode auxiliaire appelée 
	// par V get(K key) de MyTreeMap
	// de recherche d'une clef afin de retourner la valeur associée

	public V get(K key) {
		// si la clef est égale à key
		// retourner la valeur associée
		// ....
		if (this.key.compareTo(key)==0) return value;

		// si la clef de la racine est supérieure à la clef cherchée
		// on appelle get sur le sous-arbre gauche
		// ....

        else if(this.key.compareTo(key)>0) {
            if (left== null) return null;
        else return this.left.get(key);}
		// si la clef de la racine est supérieure à la clef cherchée
		// on appelle get sur le sous-arbre droite
		// ....
		else {
            if (right == null) return null; return this.right.get(key);
	}
    }
	
	public void keySet(Set<K> res) {
        res.add(this.key);
        if(left!= null) left.keySet(res);
        if(right!= null) right.keySet(res);
    }
	
	public void keySetPrefixe(ArrayList<K> res) {
		// à écrire
        res.add(key);
        if(left!= null)
            left.keySetPrefixe(res);
        if(right!= null) right.keySetPrefixe(res);

	}

	public int nbFeuilles() {
        int nb = 0;

        if(left== null&& right== null)
            nb++;
        if(left!= null){
            nb+=left.nbFeuilles();}
        if(right!= null){
            nb+=right.nbFeuilles();
        }
        
		return nb;
	}
}
