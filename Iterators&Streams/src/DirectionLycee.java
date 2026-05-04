public class DirectionLycee{

private EmployeLycee proviseur, proviseurAdjoint, conseillerPrincipaldEducation,
gestionnaire, chefDeTravaux;

public DirectionLycee() {}

public EmployeLycee getProviseur() {return proviseur;}

public void setProviseur(EmployeLycee proviseur) {this.proviseur = proviseur;}

public EmployeLycee getProviseurAdjoint() {return proviseurAdjoint;}

public void setProviseurAdjoint(EmployeLycee proviseurAdjoint)
{this.proviseurAdjoint = proviseurAdjoint;}

public EmployeLycee getConseillerPrincipaldEducation()
{return conseillerPrincipaldEducation;}

public void setConseillerPrincipaldEducation(EmployeLycee conseillerPrincipaldEducation)
{this.conseillerPrincipaldEducation = conseillerPrincipaldEducation;}

public EmployeLycee getGestionnaire() {return gestionnaire;}

public void setGestionnaire(EmployeLycee gestionnaire) {this.gestionnaire = gestionnaire;}

public EmployeLycee getChefDeTravaux() {return chefDeTravaux;}

public void setChefDeTravaux(EmployeLycee chefDeTravaux)
{this.chefDeTravaux = chefDeTravaux;}

public String toString() {
String res ="Direction du lycee "+"\nproviseur "+this.getProviseur()
+"\nproviseur adjoint "+this.getProviseurAdjoint()
+"\ngestionnaire "+this.getGestionnaire()
+"\nCPE "+this.getConseillerPrincipaldEducation()
+"\nChef de travaux "+this.getChefDeTravaux();
return res;
}

public int ageMoyen() {
return (this.getProviseur().getAge()+this.getProviseurAdjoint().getAge()+
this.getConseillerPrincipaldEducation().getAge()+
this.getGestionnaire().getAge()+
this.getChefDeTravaux().getAge())/5;
}

}