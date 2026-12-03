package hauntedhousehill;

import static hauntedhousehill.Enemy.pullEnemyT1;
import static hauntedhousehill.Enemy.pullEnemyT2;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class BattleScreenGUI2 
{
    JFrame battleScreen;
    JPanel enemyPanel;
    JPanel enemyHPPanel;
    JLabel enemyHPLabel;
    JLabel enemyHPAmount;
    JPanel enemyHPAmountPanel;
    JPanel HPPanel;
    JLabel HPLabel;
    JLabel HPAmount;
    JPanel HPAmountPanel;
    JPanel APPanel;
    JLabel APLabel;
    JLabel APAmount;
    JPanel APAmountPanel;
    Font amountFont = new Font("Arial", Font.PLAIN,30);
    Font buttonFont = new Font("Arial", Font.PLAIN,80);
    JPanel attackPanel;
    JButton attackButton;
    JPanel skill1Panel;
    JButton skill1Button;
    JPanel skill2Panel;
    JButton skill2Button;
    JPanel statPanel;
    JButton statButton;
    
    /*JPanel defendPanel;
    JButton defendButton;
    */
    public BattleScreenGUI2()
            {
                
            }
    public BattleScreenGUI2(Player thePlayer)
    {

        if(thePlayer.getKills() == 9)
        {
            new TextBoxScreen4(thePlayer);
        }
        if(thePlayer.getKills() == 12)
        {
            new BossTextScreen(thePlayer);
        }
        
        
        Enemy currentEnemy = pullEnemyT2();
        
        
        battleScreen = new JFrame();
        battleScreen.setSize(1400,900);
        battleScreen.setTitle("Haunted House On The Hill");
        battleScreen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        battleScreen.getContentPane().setBackground(Color.black);
        battleScreen.setLayout(null);
        //battleScreen.setVisible(true);
        
        enemyPanel = new JPanel();
        enemyPanel.setBounds(90,25,1200,500);
        enemyPanel.setBackground(Color.pink);
        battleScreen.add(enemyPanel);
        enemyHPAmountPanel = new JPanel();
        enemyHPAmountPanel.setBounds(90,10,100,50);
        enemyHPAmountPanel.setBackground(Color.white);
        String name = currentEnemy.getName();
        enemyHPLabel = new JLabel(name);
        enemyHPLabel.setForeground(Color.black);
        enemyHPAmountPanel.add(enemyHPLabel);
        enemyHPLabel.setFont(amountFont);
        enemyPanel.add(enemyHPAmountPanel);
        
        enemyHPPanel = new JPanel();
        enemyHPPanel.setBounds(180,10,250,50);
        enemyHPPanel.setBackground(Color.green);
        int enemyHp = currentEnemy.getMaxHp();
        enemyHPAmount = new JLabel(String.valueOf(enemyHp));
        enemyHPAmount.setForeground(Color.black);
        enemyHPAmount.setFont(amountFont);
        enemyHPPanel.add(enemyHPAmount);
        enemyPanel.add(enemyHPPanel);
        
        HPAmountPanel = new JPanel();
        HPAmountPanel.setBounds(90,550,100,50);
        HPAmountPanel.setBackground(Color.white);
        HPLabel = new JLabel("HP:");
        HPLabel.setForeground(Color.black);
        HPAmountPanel.add(HPLabel);
        HPLabel.setFont(amountFont);
        battleScreen.add(HPAmountPanel);
        
        HPPanel = new JPanel();
        HPPanel.setBounds(180,550,250,50);
        HPPanel.setBackground(Color.green);
        int hp = thePlayer.getCurrentHp();
        HPAmount = new JLabel(String.valueOf(hp));
        HPAmount.setForeground(Color.black);
        HPAmount.setFont(amountFont);
        HPPanel.add(HPAmount);
        battleScreen.add(HPPanel);
        
        APAmountPanel = new JPanel();
        APAmountPanel.setBounds(950,550,100,50);
        APAmountPanel.setBackground(Color.white);
        APAmount = new JLabel("AP:");
        APAmount.setForeground(Color.black);
        APAmountPanel.add(APAmount);
        APAmount.setFont(amountFont);
        battleScreen.add(APAmountPanel);
        
        APPanel = new JPanel();
        APPanel.setBounds(1040,550,250,50);
        APPanel.setBackground(Color.blue);
        int ap = thePlayer.getCurrentAp();
        APLabel = new JLabel(String.valueOf(ap));
        APLabel.setForeground(Color.black);
        APLabel.setFont(amountFont);
        APPanel.add(APLabel);
        battleScreen.add(APPanel);
        
        attackPanel = new JPanel();
        attackPanel.setBounds(90,650,300,200);
        attackPanel.setBackground(Color.black);
        attackButton = new JButton("Attack");
        attackButton.setBackground(Color.black);
        attackButton.setForeground(Color.white);
        attackButton.setFont(buttonFont);
        attackPanel.add(attackButton);
        battleScreen.add(attackPanel);
        attackButton.addActionListener((ActionEvent e) -> {
            SwingUtilities.invokeLater(() -> {     
                thePlayer.attackTarget(currentEnemy, thePlayer);
                if (currentEnemy.isAlive()) currentEnemy.attackTarget(thePlayer);
                if (!thePlayer.isAlive()) {
                    battleScreen.dispose();
                    return;
                }
                HPAmount.setText(String.valueOf(thePlayer.getCurrentHp()));
                enemyHPAmount.setText(String.valueOf(currentEnemy.getCurrentHp()));
                if(currentEnemy.getCurrentHp() <= 0)
                {
                   if(thePlayer.getKills() == 6)
                    {
                        new TextBoxScreen3(thePlayer);
                        battleScreen.dispose();
                    }
                    else
                    {
                        new BattleScreenGUI2(thePlayer);
                        battleScreen.dispose();
                    }
                }
            });
        });
        
        if(thePlayer.getCharacterClass().equals("Jobless"))
        {
            skill1Panel = new JPanel();
        skill1Panel.setBounds(90,650,1200,200);
        skill1Panel.setBackground(Color.black);
            skill1Button = new JButton("think Fast");
        skill1Button.setBackground(Color.black);
        skill1Button.setForeground(Color.white);
        skill1Button.setFont(buttonFont);
        skill1Panel.add(skill1Button);
        battleScreen.add(skill1Panel);
        skill1Button.addActionListener((ActionEvent e) -> {
            SwingUtilities.invokeLater(() -> {
                thePlayer.thinkFast();
                if (currentEnemy.isAlive()) currentEnemy.attackTarget(thePlayer);
                if (!thePlayer.isAlive()) {
                    battleScreen.dispose();
                    return;
                }
                HPAmount.setText(String.valueOf(thePlayer.getCurrentHp()));
                enemyHPAmount.setText(String.valueOf(currentEnemy.getCurrentHp()));
                APLabel.setText(String.valueOf(thePlayer.getCurrentAp()));
                if(currentEnemy.currentHp <= 0)
                {
                    int killCounter = thePlayer.kills;
                    if(thePlayer.kills == 6)
                    {
                        new TextBoxScreen3(thePlayer);
                        battleScreen.dispose();
                    }
                    else
                    {
                        new BattleScreenGUI2(thePlayer);
                        battleScreen.dispose();
                    }
                }
            });
        });
        }
        
        else if(thePlayer.getCharacterClass().equals("Boxer"))
        {
            skill1Panel = new JPanel();
        skill1Panel.setBounds(90,650,1200,200);
        skill1Panel.setBackground(Color.black);
             skill1Button = new JButton("Right Hook");
        skill1Button.setBackground(Color.black);
        skill1Button.setForeground(Color.white);
        skill1Button.setFont(buttonFont);
        skill1Panel.add(skill1Button);
        battleScreen.add(skill1Panel);
        skill1Button.addActionListener((ActionEvent e) -> {
            SwingUtilities.invokeLater(() -> {
                thePlayer.rightHook(currentEnemy, thePlayer);
                if (currentEnemy.isAlive()) currentEnemy.attackTarget(thePlayer);
                if (!thePlayer.isAlive()) {
                    battleScreen.dispose();
                    return;
                }
                HPAmount.setText(String.valueOf(thePlayer.getCurrentHp()));
                enemyHPAmount.setText(String.valueOf(currentEnemy.getCurrentHp()));
                APLabel.setText(String.valueOf(thePlayer.getCurrentAp()));
                if(currentEnemy.currentHp <= 0)
                {
                    int killCounter = thePlayer.kills;
                    if(thePlayer.kills == 6)
                    {
                        new TextBoxScreen3(thePlayer);
                        battleScreen.dispose();
                    }
                    else
                    {
                        new BattleScreenGUI2(thePlayer);
                        battleScreen.dispose();
                    }
                }
            });
        });
        }
        
        else if(thePlayer.getCharacterClass().equals("Doctor"))
        {
            skill1Panel = new JPanel();
        skill1Panel.setBounds(90,650,1200,200);
        skill1Panel.setBackground(Color.black);
             skill1Button = new JButton("Medicine");
        skill1Button.setBackground(Color.black);
        skill1Button.setForeground(Color.white);
        skill1Button.setFont(buttonFont);
        skill1Panel.add(skill1Button);
        battleScreen.add(skill1Panel);
        skill1Button.addActionListener((ActionEvent e) -> {
            SwingUtilities.invokeLater(() -> {
                thePlayer.takeRemedy();
                if (currentEnemy.isAlive()) currentEnemy.attackTarget(thePlayer);
                if (!thePlayer.isAlive()) {
                    battleScreen.dispose();
                    return;
                }
                HPAmount.setText(String.valueOf(thePlayer.getCurrentHp()));
                enemyHPAmount.setText(String.valueOf(currentEnemy.getCurrentHp()));
                APLabel.setText(String.valueOf(thePlayer.getCurrentAp()));
                if(currentEnemy.currentHp <= 0)
                {
                    int killCounter = thePlayer.kills;
                    if(thePlayer.kills == 6)
                    {
                        new TextBoxScreen3(thePlayer);
                        battleScreen.dispose();
                    }
                    else
                    {
                        new BattleScreenGUI2(thePlayer);
                        battleScreen.dispose();
                    }
                }
            });
        });
        }
        
        else if(thePlayer.getCharacterClass().equals("Detective"))
        {
            skill1Panel = new JPanel();
        skill1Panel.setBounds(90,650,1200,200);
        skill1Panel.setBackground(Color.black);
             skill1Button = new JButton("Gun");
        skill1Button.setBackground(Color.black);
        skill1Button.setForeground(Color.white);
        skill1Button.setFont(buttonFont);
        skill1Panel.add(skill1Button);
        battleScreen.add(skill1Panel);
        skill1Button.addActionListener((ActionEvent e) -> {
            SwingUtilities.invokeLater(() -> {
                thePlayer.fullMetalJacket(currentEnemy, thePlayer);
                if (currentEnemy.isAlive()) currentEnemy.attackTarget(thePlayer);
                if (!thePlayer.isAlive()) {
                    battleScreen.dispose();
                    return;
                }
                HPAmount.setText(String.valueOf(thePlayer.getCurrentHp()));
                enemyHPAmount.setText(String.valueOf(currentEnemy.getCurrentHp()));
                APLabel.setText(String.valueOf(thePlayer.getCurrentAp()));
                if(currentEnemy.currentHp <= 0)
                {
                    int killCounter = thePlayer.kills;
                    if(thePlayer.kills == 6)
                    {
                        new TextBoxScreen3(thePlayer);
                        battleScreen.dispose();
                    }
                    else
                    {
                        new BattleScreenGUI2(thePlayer);
                        battleScreen.dispose();
                    }
                }
            });
        });
        }
        
        if(thePlayer.getCharacterClass().equals("Jobless"))
        {
        skill2Panel = new JPanel();
        skill2Panel.setBounds(90,650,2100,200);
        skill2Panel.setBackground(Color.black);
        skill2Button = new JButton("Underdog");
        skill2Button.setBackground(Color.black);
        skill2Button.setForeground(Color.white);
        skill2Button.setFont(buttonFont);
        skill2Panel.add(skill2Button);
        battleScreen.add(skill2Panel);
        skill2Button.addActionListener((ActionEvent e) -> {
            SwingUtilities.invokeLater(() -> {
                thePlayer.underDog(currentEnemy);
                if (currentEnemy.isAlive()) currentEnemy.attackTarget(thePlayer);
                if (!thePlayer.isAlive()) {
                    battleScreen.dispose();
                    return;
                }
                HPAmount.setText(String.valueOf(thePlayer.getCurrentHp()));
                enemyHPAmount.setText(String.valueOf(currentEnemy.getCurrentHp()));
                APLabel.setText(String.valueOf(thePlayer.getCurrentAp()));
                if(currentEnemy.currentHp <= 0)
                {
                    int killCounter = thePlayer.kills;
                    if(thePlayer.kills == 6)
                    {
                        new TextBoxScreen3(thePlayer);
                        battleScreen.dispose();
                    }
                    else
                    {
                        new BattleScreenGUI2(thePlayer);
                        battleScreen.dispose();
                    }
                }

            });
        });
        }
        else if(thePlayer.getCharacterClass().equals("Boxer"))
        {
        skill2Panel = new JPanel();
        skill2Panel.setBounds(90,650,2100,200);
        skill2Panel.setBackground(Color.black);
        skill2Button = new JButton("Block");
        skill2Button.setBackground(Color.black);
        skill2Button.setForeground(Color.white);
        skill2Button.setFont(buttonFont);
        skill2Panel.add(skill2Button);
        battleScreen.add(skill2Panel);
        skill2Button.addActionListener((ActionEvent e) -> {
            SwingUtilities.invokeLater(() -> {
                thePlayer.perfectBlock(currentEnemy);
                if (currentEnemy.isAlive()) currentEnemy.attackTarget(thePlayer);
                if (!thePlayer.isAlive()) {
                    battleScreen.dispose();
                    return;
                }
                HPAmount.setText(String.valueOf(thePlayer.getCurrentHp()));
                enemyHPAmount.setText(String.valueOf(currentEnemy.getCurrentHp()));
                APLabel.setText(String.valueOf(thePlayer.getCurrentAp()));
                if(currentEnemy.currentHp <= 0)
                {
                    int killCounter = thePlayer.kills;
                    if(thePlayer.kills == 6)
                    {
                        new TextBoxScreen3(thePlayer);
                        battleScreen.dispose();
                    }
                    else
                    {
                        new BattleScreenGUI2(thePlayer);
                        battleScreen.dispose();
                    }
                }

            });
        });
        }
        
        else if(thePlayer.getCharacterClass().equals("Doctor"))
        {
        skill2Panel = new JPanel();
        skill2Panel.setBounds(90,650,2100,200);
        skill2Panel.setBackground(Color.black);
        skill2Button = new JButton("Scalpel");
        skill2Button.setBackground(Color.black);
        skill2Button.setForeground(Color.white);
        skill2Button.setFont(buttonFont);
        skill2Panel.add(skill2Button);
        battleScreen.add(skill2Panel);
        skill2Button.addActionListener((ActionEvent e) -> {
            SwingUtilities.invokeLater(() -> {
                thePlayer.scalpel(currentEnemy, thePlayer);
                if (currentEnemy.isAlive()) currentEnemy.attackTarget(thePlayer);
                if (!thePlayer.isAlive()) {
                    battleScreen.dispose();
                    return;
                }
                HPAmount.setText(String.valueOf(thePlayer.getCurrentHp()));
                enemyHPAmount.setText(String.valueOf(currentEnemy.getCurrentHp()));
                APLabel.setText(String.valueOf(thePlayer.getCurrentAp()));
                if(currentEnemy.currentHp <= 0)
                {
                    int killCounter = thePlayer.kills;
                    if(thePlayer.kills == 6)
                    {
                        new TextBoxScreen3(thePlayer);
                        battleScreen.dispose();
                    }
                    else
                    {
                        new BattleScreenGUI2(thePlayer);
                        battleScreen.dispose();
                    }
                }

            });
        });
        }
        
        else if(thePlayer.getCharacterClass().equals("Detective"))
        {
        skill2Panel = new JPanel();
        skill2Panel.setBounds(90,650,2100,200);
        skill2Panel.setBackground(Color.black);
        skill2Button = new JButton("chase");
        skill2Button.setBackground(Color.black);
        skill2Button.setForeground(Color.white);
        skill2Button.setFont(buttonFont);
        skill2Panel.add(skill2Button);
        battleScreen.add(skill2Panel);
        skill2Button.addActionListener((ActionEvent e) -> {
            SwingUtilities.invokeLater(() -> {
                thePlayer.chase(currentEnemy);
                enemyPanel.setBackground(Color.red);
                enemyPanel.setBackground(Color.pink);
                if (currentEnemy.isAlive()) currentEnemy.attackTarget(thePlayer);
                if (!thePlayer.isAlive()) {
                    battleScreen.dispose();
                    return;
                }
                HPAmount.setText(String.valueOf(thePlayer.getCurrentHp()));
                enemyHPAmount.setText(String.valueOf(currentEnemy.getCurrentHp()));
                APLabel.setText(String.valueOf(thePlayer.getCurrentAp()));
                if(currentEnemy.currentHp <= 0)
                {
                    int killCounter = thePlayer.kills;
                    if(thePlayer.kills == 6)
                    {
                        new TextBoxScreen3(thePlayer);
                        battleScreen.dispose();
                    }
                    else
                    {
                        new BattleScreenGUI2(thePlayer);
                        battleScreen.dispose();
                    }
                }

            });
        });
        }
       
        
        /*skillPanel = new JPanel();
        skillPanel.setBounds(90,650,2100,200);
        skillPanel.setBackground(Color.black);
        skillButton = new JButton("Skills");
        skillButton.setBackground(Color.black);
        skillButton.setForeground(Color.white);
        skillButton.setFont(buttonFont);
        skillPanel.add(skillButton);
        battleScreen.add(skillPanel);
        skillButton.addActionListener((ActionEvent e) -> {
            SwingUtilities.invokeLater(() -> {
                
                
            });
        });
        /*
        
        /*statPanel = new JPanel();
        statPanel.setBounds(90,650,1400,200);
        statPanel.setBackground(Color.black);
        statButton = new JButton("Stats");
        statButton.setBackground(Color.black);
        statButton.setForeground(Color.white);
        statButton.setFont(buttonFont);
        statPanel.add(statButton);
        battleScreen.add(statPanel);
        */
        
        /*defendPanel = new JPanel();
        defendPanel.setBounds(90,650,1400,200);
        defendPanel.setBackground(Color.black);
        defendButton = new JButton("Defend");
        defendButton.setBackground(Color.black);
        defendButton.setForeground(Color.white);
        defendButton.setFont(buttonFont);
        defendPanel.add(statButton);
        battleScreen.add(defendPanel);
        */
        
        GameLayout.show(battleScreen);
        
        
    }
    
    
    
}
