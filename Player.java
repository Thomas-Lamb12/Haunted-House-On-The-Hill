package hauntedhousehill;

import java.util.ArrayList;

public class Player extends Entity {
    // Player Varibles: id, name, maxHP, speed, currentHp, defence, attack || cClass, maxAp, currentAp, level, exp
    
    protected String cClass;
    protected int maxAp;
    protected int currentAp;
    protected int level;
    protected int exp;
    protected int kills;
    
    public Player(
            String cClass,
            String name,
            int kills,
            int id,
            int maxHp,
            int currentHp,
            int attack,
            int speed,
            int defence,
            int level,
            int exp,
            int maxAp,
            int currentAp) {
        
        super(name,id,maxHp,currentHp,attack,speed,defence);

        this.cClass = cClass;
        this.kills = kills;
        this.maxAp = maxAp;
        this.currentAp = maxAp;
        this.level = level;
        this.exp = 0;
    }

    public boolean spendAp(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "AP cost cannot be negative.");
        }

        if (currentAp < amount) {
            return false;
        }

        currentAp -= amount;
        return true;
    }

    public void restoreAp(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "AP restoration cannot be negative.");
        }

        currentAp = Math.min(maxAp, currentAp + amount);
    }

    // getters
    public String getCharacterClass() {
        return cClass;
    }
    public int getCurrentAp() {
        return currentAp;
    }
    public int getMaxAp() {
        return maxAp;
    }
    public int getLevel(){
        return level;
    }
    public int getExp(){
        return exp;
    }
    public int getKills(){
        return kills;
    }
    
    // setters
    public void setCurrentHp(int newHp){
        this.currentHp = newHp;
    }
    public void setCurrentAp(int newAp){
        this.currentAp = newAp;
    }
    public void setCClass(String newC){
        this.cClass = newC;
    }
    public void setMaxAp(int newMaxAp){
        this.maxAp = newMaxAp;
    }
    public void setLevel(int newLevel){
        this.level = newLevel;
    }
    public void incLevel(){
        level++;
    }
    public void setExp(int newExp){
        this.exp = newExp;
    }
    public void setKills(int newKills){
        this.kills = newKills;
    }
    
    // important method for player level up, calls levelUp if exp > 3
    public void gainExp(){
        this.exp = exp + 1;
        if (exp == 3){
            this.levelUp();
            this.currentHp = this.maxHp;
            this.currentAp = this.maxAp;
        }
    }
    
    public void levelUp(){
        // player levelup and exp reset
        this.level++;
        this.exp = 0;
        
        // gets the players current values, transforms them into doubles and applies lvl up bonus (rounded up)
        double mathMaxHp = this.maxHp + Math.ceil(this.getMaxHp() * .2);
        double mathAttack = this.attack + Math.ceil(this.getAttack() * .2);
        double mathSpeed = this.speed + Math.ceil(this.getSpeed() * .2);
        double mathDefence = this.defence + Math.ceil(this.getDefence() *.2);
        double mathMaxAp = this.maxAp + Math.ceil(this.getMaxAp() * .2);
        
        // typecasted stats to be given back to player
        int newMaxHp = (int)mathMaxHp;
        int newAttack = (int)mathAttack;
        int newSpeed = (int)mathSpeed;
        int newDefence = (int)mathDefence;
        int newMaxAp = (int)mathMaxAp;
        
        // setters for players stats and end of method
        this.setMaxHP(newMaxHp);
        this.setAttack(newAttack);
        this.setSpeed(newSpeed);
        this.setDefence(newDefence);
        this.setMaxAp(newMaxAp);
        this.setCurrentHp(newMaxHp);
        this.setCurrentAp(newMaxAp);
    }
    
    // method for giving the player their class, player ID is 0
    public static Player createPlayer(int classChoice){
        if (classChoice == 1){
            Player thePlayer = new Player(
            "Jobless", "empty", 0, 0, 100, 100, 8, 15, 3, 1, 0, 30, 30);
            return thePlayer;
        }
        if (classChoice == 2){
            Player thePlayer = new Player(
            "Boxer", "empty", 0, 0, 80, 80, 12, 20, 1, 1, 0, 20, 20);
            return thePlayer;
        }
        if (classChoice == 3){
            Player thePlayer = new Player(
            "Doctor", "empty", 0, 0, 80, 80, 6, 12, 5, 1, 0, 20, 20);
            return thePlayer;
        }
        if (classChoice == 4){
            Player thePlayer = new Player(
            "Detective", "empty", 0, 0, 120, 120, 6, 20, 1, 1, 0, 50, 50);
            return thePlayer;
        }
        else{
            Player thePlayer = new Player(
            "FIXME", "FIXME", 0, 0, 1000, 1000, 800, 150, 300, 1, 0, 300, 300);
            return thePlayer;
        }
    }
    
    public boolean checkAp(){
        if (this.currentAp < 5){
            return true;
        }
        else {
            return false;
        }
    }
    
    //Boxer Skills
    //thePlayer.rightHook(currentEnemy, thePlayer);
    public void rightHook(Enemy target, Player thePlayer){
        if (checkAp()){
            return;
        }
        this.currentAp -= 5;
        double attackPowerDbl = this.attack + (this.attack * .5);
        int accuracyDeviation;
        int attackPower = (int)(attackPowerDbl);
        
        if (target.speed - this.speed < 0){
            accuracyDeviation = 25;
        }
        else{
            accuracyDeviation = (target.speed - this.speed) + 25;
        }
        int accRoll = (int)((Math.random() * (100)) + (1));
        if (accRoll <= accuracyDeviation){
            return;
        }
        target.takeDamage(attackPower, thePlayer);
    }
    
    // thePlayer.perfectBlock(currentEnemy);
    public void perfectBlock(Enemy target){
        if (checkAp()){
            return;
        }
        this.currentAp -= 5;
        int blockAmount = target.attack;
        
        this.heal(blockAmount);
        this.attack += 1;
        target.defence -= 5;
    }

    //Doctor Skills
    // thePlayer.takeRemedy();
    public void takeRemedy(){
        if (checkAp()){
            return;
        }
        this.currentAp -= 5;
        int amount = (int)this.maxHp/2;
        this.heal(amount);
        this.defence += 1;
    }
    
    // thePlayer.scalpel(currentEnemy, thePlayer);
    public void scalpel(Enemy target, Player thePlayer){
        if (checkAp()){
            return;
        }
        this.currentAp -= 5;
        double attackPowerDbl = this.attack + (this.attack * .25);
        int accuracyBonus;
        int attackPower = (int)attackPowerDbl;
        
        if (target.speed - this.speed < 0){
            accuracyBonus = (this.speed = target.speed) + 25;
        }
        else{
            accuracyBonus = 25 - (target.speed);
        }
        int accRoll = (int)((Math.random() * (100)) + (1 + accuracyBonus));
        target.takeDamage(attackPower, thePlayer);
    }

    //Jobless Skills
    //thePlayer.underDog();
    public void thinkFast(){
        if (checkAp()){
            return;
        }
        this.currentAp -= 15;
        
        this.attack += 2;
        this.speed += 2;
        this.defence += 2;
        this.maxHp += 4;
    }
    //thePlayer.underDog(currentEnemy);
    public void underDog(Enemy target){
        this.currentAp += 15;
        
        target.attack += 2;
        target.speed += 2;
        target.defence += 2;
        target.maxHp += 4;
    }

    //Detective Skills
    //thePlayer.fmj(currentEnemy, thePlayer);
    public void fullMetalJacket(Enemy target, Player thePlayer){
        if (checkAp()){
            return;
        }
        
        this.currentAp -= 5;
        double attackPowerDbl = this.attack + (this.attack * .25);
        int accuracyDeviation;
        int accuracyBonus;
        int attackPower = (int)attackPowerDbl;
        
        if (target.speed - this.speed < 0){
            accuracyDeviation = 10;
            accuracyBonus = Math.abs(target.speed - this.speed);
        }
        else{
            accuracyDeviation = (target.speed - this.speed) + 10;
            accuracyBonus = 0;
        }
        int accRoll = (int)((Math.random() * (100)) + (1 + accuracyBonus));
        if (accRoll <= accuracyDeviation){
            return;
        }
        target.takeDamage(attackPower, thePlayer);
        
        
    }
    // thePlayer.chase(currentEnemy);
    public void chase(Enemy target){
        if (checkAp()){
            return;
        }
        this.currentAp -= 5;
        this.speed += 2;
        target.speed -= 5;
    }
    
    //character classes (boxer, doctor, detective, jobless)
    // boxer: atk 12,hp 80, def 1, speed 20, ap 20 || skills: right-hook, perfect block
    // doctor: atk 6,hp 80, def 5, speed 12, ap 20 || skills: pop pill, poison
    // jobless: atk 8, hp 100, def 3, speed 15, ap 30 || skills: fight or flight, ???
    // detective: atk 6, hp 120, def 1, speed 20, ap 50 || skills: full metal jacket, prosecution
    
    // level up heal and stat inc (20%)
    
    // inventory items initalized here as an arraylist
    
    /*if (characterClass == null) {
            throw new IllegalArgumentException(
                    "Please select a character class.");
    */
}
