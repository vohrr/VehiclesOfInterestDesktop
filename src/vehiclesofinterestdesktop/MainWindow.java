/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vehiclesofinterestdesktop;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import java.util.stream.Stream;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Matthew
 */
public class MainWindow extends javax.swing.JFrame {

    private VehiclesOfInterestController _controller;
    private String[] vehiclesOfInterestColumns = { "License Plate #",
                "Reason",
                "Make",
                "Model",
                "Year",
                "Color",
                "Owner",
                "Owner Phone"};
    private String[][] vehicles;
    /**
     * Creates new form MainWindow
     */
    public MainWindow() {
        _controller = new VehiclesOfInterestController();
        this.vehicles = _controller.allVehicleOfInterest();
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/resources/Seal_of_the_Maryland_State_Police.png"));
        setIconImage(icon);
        initComponents();
    }
    
    private void OpenAddEditModelModal(boolean isNew) {
        AddEditModelDialog modal;
        if(isNew){
            modal = new AddEditModelDialog(this, _controller, "", "", false);
        }
        else{
            String model = jTableModels.getValueAt(jTableModels.getSelectedRow(),0).toString();
            String make = jTableModels.getValueAt(jTableModels.getSelectedRow(),1).toString();
            ArrayList<String> activeModels = new ArrayList<String>(Arrays.asList(GetColumnDataByIndex(this.vehicles, 3, true)));
            modal = new AddEditModelDialog(this, _controller, model, make, activeModels.contains(model));
        }
        CenterModal(modal);
        modal.setVisible(true);
    }
    
    private boolean IsObjectInUse(String objectPk, int dataIndex) {
        ArrayList<String> objectsInUse = new ArrayList<String>(Arrays.asList(GetColumnDataByIndex(this.vehicles, dataIndex, true)));
        return objectsInUse.contains(objectPk);
    }
    
    private boolean IsMakeInUse(String objectPk, int dataIndex) {
        String[][] table = _controller.allVehicleModel();
        ArrayList<String> objectsInUse = new ArrayList<String>(Arrays.asList(GetColumnDataByIndex(table, dataIndex, true)));
        return objectsInUse.contains(objectPk);
    }
    
    private void OpenAddEditReasonModal(boolean isNew) {
        AddEditReasonDialog modal;
        if(isNew) {
            modal = new AddEditReasonDialog(this, _controller, "", "", false);
        }
        else {
            String reason = jTableReasons.getValueAt(jTableReasons.getSelectedRow(),0).toString();
            String description = jTableReasons.getValueAt(jTableReasons.getSelectedRow(),1).toString();
            modal = new AddEditReasonDialog(this, _controller, reason, description, IsObjectInUse(reason, 1));
        }        
        CenterModal(modal);
        modal.setVisible(true);
    }
    
    private void OpenAddEditMakeModal(boolean isNew) {
        AddEditMakeDialog modal;
        if(isNew) {
             modal = new AddEditMakeDialog(this, _controller, "", false);
        }
        else {
            String make = jTableMakes.getValueAt(jTableMakes.getSelectedRow(),0).toString();
            modal = new AddEditMakeDialog(this, _controller, make, IsMakeInUse(make, 1));
        }
        CenterModal(modal);
        modal.setVisible(true);
    }
    
    private void EnableDisableSaveVehicle() {
        String lpn = jTextLicensePlate_Vehicle.getText();
        if(lpn.isBlank() || lpn.isEmpty()) {
            jBtnSaveAddNewVehicle.setEnabled(false);
            jBtnSaveVehicle.setEnabled(false);
            return;
        }
        
        int reason = jComboReasonList_Vehicle.getSelectedIndex();
        if(reason < 1) {
            jBtnSaveAddNewVehicle.setEnabled(false);
            jBtnSaveVehicle.setEnabled(false);
            return;
        }
        
        int make = jComboMake_Vehicle.getSelectedIndex();
        if(make < 1) {
            jBtnSaveAddNewVehicle.setEnabled(false);
            jBtnSaveVehicle.setEnabled(false);
            return;
        }
        
        int model = jComboModel_Vehicle.getSelectedIndex();
        if(model < 1) {
            jBtnSaveAddNewVehicle.setEnabled(false);
            jBtnSaveVehicle.setEnabled(false);
            return;
        }
        
        jBtnSaveAddNewVehicle.setEnabled(true);
        jBtnSaveVehicle.setEnabled(true);
    }
    
    private void CenterModal(JDialog modal) {
        //center on screen
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int frameWidth = modal.getWidth();
        int frameHeight = modal.getHeight();
        int x = (screenSize.width - frameWidth)/2;
        int y = (screenSize.height - frameHeight)/2;
        modal.setLocation(x, y);
    }
    
    private void ClearAddEditVehicleForm() {
        jLabelAddEditVehicleHeader.setText("Add Vehicle");
        jLabelSaveMessage.setText("");
        jLabelSaveMessage.setVisible(false);
        jComboMake_Vehicle.setSelectedIndex(0);
        jComboModel_Vehicle.setSelectedIndex(0);
        jComboReasonList_Vehicle.setSelectedIndex(0);
        jTextLicensePlate_Vehicle.setText("");
        jTextLicensePlate_Vehicle.setEnabled(true);
        jTextOwner_Vehicle.setText("");
        jTextPhoneNumber_Vehicle.setText("");
        jTextColor_Vehicle.setText("");
        jTextYear_Vehicle.setText("");
        EnableDisableSaveVehicle();
    }
    
    private void LoadAddEditFormData(){
        DefaultTableModel model = (DefaultTableModel)jTableVehicles.getModel();
        Vector<Object> row = (Vector<Object>) model.getDataVector().elementAt(jTableVehicles.getSelectedRow());
        jTextLicensePlate_Vehicle.setText(row.firstElement().toString());
        jTextLicensePlate_Vehicle.setEnabled(false);
        jComboReasonList_Vehicle.setSelectedItem(row.get(1));
        jComboMake_Vehicle.setSelectedItem(row.get(2));
        jComboModel_Vehicle.setSelectedItem(row.get(3));
        jTextYear_Vehicle.setText(row.get(4).toString());
        jTextColor_Vehicle.setText(row.get(5).toString());
        jTextOwner_Vehicle.setText(row.get(6).toString());
        jTextPhoneNumber_Vehicle.setText(row.get(7).toString());  
        jLabelSaveMessage.setText("");
        jLabelSaveMessage.setVisible(false);
        EnableDisableSaveVehicle();
    }
    
    private void CenterModal(ConfirmationModal modal) {
        //center on screen
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int frameWidth = modal.getWidth();
        int frameHeight = modal.getHeight();
        int x = (screenSize.width - frameWidth)/2;
        int y = (screenSize.height - frameHeight)/2;
        modal.setLocation(x, y);
    }
    
    
    public void EnableEditDelete(int selectedIndex, JButton edit, JButton delete) {
        if(edit != null) {
            edit.setEnabled(selectedIndex != -1);
        }
        if(delete != null) {
            delete.setEnabled(selectedIndex != -1);
        }
    }
    
    private void RefreshSearchControls() {
       RefreshFindVehiclesTable();
       jComboReasonListSearch.setModel(RefreshReasonList());
       jComboMakeSearch.setModel(RefreshMakeList());
       jComboModelListSearch.setModel(RefreshJComboModelListSearch(jComboMakeSearch));
       jComboColorListSearch.setModel(RefreshColorList());
       jComboYearListSearch.setModel(RefreshYearList());
    }
    
    private DefaultComboBoxModel RefreshYearList() {
        String[] years = GetColumnDataByIndex(this.vehicles, 4, true);
        DefaultComboBoxModel yearComboModel = new DefaultComboBoxModel<String>(years);
        yearComboModel.insertElementAt("Select a year..", 0);
        yearComboModel.setSelectedItem(yearComboModel.getElementAt(0));
        return yearComboModel;
    }
    
    private DefaultComboBoxModel RefreshColorList() {
        String[] colors = GetColumnDataByIndex(this.vehicles, 5, true);
        DefaultComboBoxModel colorComboModel = new DefaultComboBoxModel<String>(colors);
        colorComboModel.insertElementAt("Select a color..", 0);
        colorComboModel.setSelectedItem(colorComboModel.getElementAt(0));
        return colorComboModel;
    }
    
    public void RefreshReasonLists() {
        jComboReasonListSearch.setModel(RefreshReasonList());
        jComboReasonList_Vehicle.setModel(RefreshReasonList());
    }
    
    public void RefreshModelLists() {
        jComboModelListSearch.setModel(RefreshJComboModelListSearch(jComboMakeSearch));
        jComboModel_Vehicle.setModel(RefreshJComboModelListSearch(jComboMake_Vehicle));
    }
    
    public void RefreshMakeLists() {
        jComboMakeSearch.setModel(RefreshMakeList());
        jComboMake_Vehicle.setModel(RefreshMakeList());
    }

    private DefaultComboBoxModel RefreshReasonList() {
        DefaultComboBoxModel reasonComboModel = new DefaultComboBoxModel<String>(_controller.allReasonsForInterestKey());
        reasonComboModel.insertElementAt("Select a reason..", 0);
        reasonComboModel.setSelectedItem(reasonComboModel.getElementAt(0));
        return reasonComboModel;
    }
    
    private DefaultComboBoxModel RefreshMakeList() {
        DefaultComboBoxModel makeComboModel = new DefaultComboBoxModel<String>(_controller.allVehicleMakeKey());
        makeComboModel.insertElementAt("Select a make..", 0);
        makeComboModel.setSelectedItem(makeComboModel.getElementAt(0));
        return makeComboModel;
    }
    
    private String[] GetColumnDataByIndex(String[][] table, int index, boolean uniqueValues) {
        String [] column = new String[table.length];
        for(int i = 0; i < table.length; i++) {
            column[i] = table[i][index];
        }
        if(uniqueValues){
            ArrayList<String> filteredColumn = new ArrayList<String>();
            for(int i = 0; i < column.length; i++) {
                if(!filteredColumn.contains(column[i])){
                    filteredColumn.add(column[i]);
                }
            }
            return filteredColumn.toArray(new String[filteredColumn.size()]);
        }
        
        return column;
    }
    
    public void RefreshFindVehiclesTable(){
        this.vehicles = _controller.allVehicleOfInterest();
        jTableVehicles.setModel(new javax.swing.table.DefaultTableModel(
            this.vehicles,
            vehiclesOfInterestColumns
        ));
        EnableEditDelete(-1, jBtnEditVehicle, jBtnDeleteVehicle);
    }
    
    public void RefreshMakesTable() {
        jTableMakes.setModel(new javax.swing.table.DefaultTableModel(
            Stream.of(_controller.allVehicleMakeKey()).map(s -> new String[]{s}).toArray(String[][]::new),
            new String[] { "Make" }
        ));
        EnableEditDelete(-1, jBtnEditMake, jBtnDeleteMake);
    }
    
    public void RefreshModelsTable() {
        jTableModels.setModel(new javax.swing.table.DefaultTableModel(
            _controller.allVehicleModel(),
            new String[] { "Model", "Make" }
        ));
        EnableEditDelete(-1, jBtnEditModel, jBtnDeleteModel);
    }
    
    public void RefreshReasonsTable() {
        jTableReasons.setModel(new javax.swing.table.DefaultTableModel(
            _controller.getAllReasonsForInterest(),
            new String[] { "Reason", "Description" }
        ));
        EnableEditDelete(-1, jBtnEditReason, jBtnDeleteReason);
    } 

    private DefaultComboBoxModel RefreshJComboModelListSearch(JComboBox comboBox) {
        String[] allModels;
        int makeIdx = comboBox.getSelectedIndex();
        if(makeIdx > 0) {
            allModels = _controller.allVehicleModelByMake(comboBox.getSelectedItem().toString());
        }
        else {
            allModels = _controller.allVehicleModelKey();
        }
        
        DefaultComboBoxModel modelComboModel;
        if(allModels.length == 0) {
            modelComboModel = new DefaultComboBoxModel<String>();    
        }
        else {
            
            modelComboModel = new DefaultComboBoxModel<String>(allModels);    
        }
        modelComboModel.insertElementAt("Select a model..", 0);
        
        modelComboModel.setSelectedItem(modelComboModel.getElementAt(0));
        return modelComboModel;
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelMain = new javax.swing.JPanel();
        jPanelFindVehicles = new javax.swing.JPanel();
        jLabelFindVehiclesHeader = new javax.swing.JLabel();
        jScrollPaneVehicleSearch = new javax.swing.JScrollPane();
        jTableVehicles = new javax.swing.JTable(){
            public boolean editCellAt(int row, int column, java.util.EventObject e) {
                return false;
            }
        };
        jBtnSearchVehicles = new javax.swing.JButton();
        jBtnClearFilters = new javax.swing.JButton();
        jBtnEditVehicle = new javax.swing.JButton();
        jBtnAddVehicle = new javax.swing.JButton();
        jBtnDeleteVehicle = new javax.swing.JButton();
        jTextOwnerLPNSearch = new javax.swing.JTextField();
        jLabelOwnerLPNSearch = new javax.swing.JLabel();
        jTextPhoneSearch = new javax.swing.JTextField();
        jLabelPhoneSearch = new javax.swing.JLabel();
        jComboReasonListSearch = new javax.swing.JComboBox<>();
        jLabelReasonListSearch = new javax.swing.JLabel();
        jComboMakeSearch = new javax.swing.JComboBox<>();
        jLabelMakeListSearch = new javax.swing.JLabel();
        jComboModelListSearch = new javax.swing.JComboBox<>();
        jLabelModelListSearch = new javax.swing.JLabel();
        jComboColorListSearch = new javax.swing.JComboBox<>();
        jLabelColorListSearch = new javax.swing.JLabel();
        jLabelYearListSearch = new javax.swing.JLabel();
        jComboYearListSearch = new javax.swing.JComboBox<>();
        jPanelAddEditVehicle = new javax.swing.JPanel();
        jLabelAddEditVehicleHeader = new javax.swing.JLabel();
        jLabelReason_Vehicle = new javax.swing.JLabel();
        jComboReasonList_Vehicle = new javax.swing.JComboBox<>();
        jLabelOwnerInformation = new javax.swing.JLabel();
        jLabelOwner_Vehicle = new javax.swing.JLabel();
        jTextOwner_Vehicle = new javax.swing.JTextField();
        jLabelPhoneNumber_Vehicle = new javax.swing.JLabel();
        jTextPhoneNumber_Vehicle = new javax.swing.JTextField();
        jLabelVehicleInformation = new javax.swing.JLabel();
        jLabelMake_Vehicle = new javax.swing.JLabel();
        jComboMake_Vehicle = new javax.swing.JComboBox<>();
        jLabelModel_Vehicle = new javax.swing.JLabel();
        jComboModel_Vehicle = new javax.swing.JComboBox<>();
        jLabelColor_Vehicle = new javax.swing.JLabel();
        jTextColor_Vehicle = new javax.swing.JTextField();
        jLabelYearListSearch1 = new javax.swing.JLabel();
        jTextYear_Vehicle = new javax.swing.JTextField();
        jBtnSaveAddNewVehicle = new javax.swing.JButton();
        jLabelLicensePlate_Vehicle = new javax.swing.JLabel();
        jTextLicensePlate_Vehicle = new javax.swing.JTextField();
        jBtnBackVehicle = new javax.swing.JButton();
        jLabelSaveMessage = new javax.swing.JLabel();
        jButtonQuickAddReason = new javax.swing.JButton();
        jButtonQuickAddModel = new javax.swing.JButton();
        jButtonQuickAddMake = new javax.swing.JButton();
        jBtnSaveVehicle = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanelReasonsList = new javax.swing.JPanel();
        jLabelReasonsHeader = new javax.swing.JLabel();
        jTextReasonSearch = new javax.swing.JTextField();
        jBtnSearchReasons = new javax.swing.JButton();
        jBtnClearReasonsFilter = new javax.swing.JButton();
        jScrollPaneReasonsSearch = new javax.swing.JScrollPane();
        jTableReasons = new javax.swing.JTable(){
            public boolean editCellAt(int row, int column, java.util.EventObject e) {
                return false;
            }
        };
        jBtnAddReason = new javax.swing.JButton();
        jBtnDeleteReason = new javax.swing.JButton();
        jBtnEditReason = new javax.swing.JButton();
        jPanelMakesList = new javax.swing.JPanel();
        jLabelMakesHeader = new javax.swing.JLabel();
        jScrollPaneMakesSearch = new javax.swing.JScrollPane();
        jTableMakes = new javax.swing.JTable(){
            public boolean editCellAt(int row, int column, java.util.EventObject e) {
                return false;
            }
        };
        jBtnSearchMakes = new javax.swing.JButton();
        jBtnClearMakesFilter = new javax.swing.JButton();
        jBtnAddMake = new javax.swing.JButton();
        jBtnDeleteMake = new javax.swing.JButton();
        jTextMakeSearch = new javax.swing.JTextField();
        jBtnEditMake = new javax.swing.JButton();
        jPanelModelsList = new javax.swing.JPanel();
        jLabelModelsHeader = new javax.swing.JLabel();
        jScrollPaneModelsSearch = new javax.swing.JScrollPane();
        jTableModels = new javax.swing.JTable(){
            public boolean editCellAt(int row, int column, java.util.EventObject e) {
                return false;
            }
        };
        jBtnSearchModels = new javax.swing.JButton();
        jBtnClearModelsFilter = new javax.swing.JButton();
        jBtnAddModel = new javax.swing.JButton();
        jBtnDeleteModel = new javax.swing.JButton();
        jTextModelSearch = new javax.swing.JTextField();
        jBtnEditModel = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jSeparator1 = new javax.swing.JSeparator();
        jPanelSidebar = new javax.swing.JPanel();
        jBtnSearchVehiclesSidebar = new javax.swing.JButton();
        jBtnAddVehicleSidebar = new javax.swing.JButton();
        jBtnReasonsSidebar = new javax.swing.JButton();
        jBtnMakesSidebar = new javax.swing.JButton();
        jBtnModelsSidebar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Maryland Police Department - Vehicles of Interest");
        setMinimumSize(new java.awt.Dimension(1290, 920));
        setPreferredSize(new java.awt.Dimension(1380, 1020));
        setResizable(false);
        setSize(new java.awt.Dimension(1380, 1020));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanelMain.setLayout(new java.awt.CardLayout());

        jLabelFindVehiclesHeader.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabelFindVehiclesHeader.setLabelFor(jLabelFindVehiclesHeader);
        jLabelFindVehiclesHeader.setText("Find Vehicles of Interest");

        jScrollPaneVehicleSearch.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N

        jTableVehicles.getTableHeader().setReorderingAllowed(false);
        jTableVehicles.setAutoCreateRowSorter(true);
        jTableVehicles.setModel(new javax.swing.table.DefaultTableModel(
            _controller.allVehicleOfInterest(),
            vehiclesOfInterestColumns
        ));
        jTableVehicles.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTableVehicles.setEditingColumn(0);
        jTableVehicles.setEditingRow(0);
        jTableVehicles.setName("Vehicles"); // NOI18N
        jTableVehicles.setRowHeight(30);
        jTableVehicles.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTableVehicles.setShowGrid(true);
        jTableVehicles.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableVehiclesMouseClicked(evt);
            }
        });
        jScrollPaneVehicleSearch.setViewportView(jTableVehicles);

        jBtnSearchVehicles.setBackground(new java.awt.Color(204, 204, 204));
        jBtnSearchVehicles.setForeground(new java.awt.Color(0, 0, 0));
        jBtnSearchVehicles.setText("Search");
        jBtnSearchVehicles.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnSearchVehiclesActionPerformed(evt);
            }
        });

        jBtnClearFilters.setBackground(new java.awt.Color(255, 255, 255));
        jBtnClearFilters.setForeground(new java.awt.Color(0, 0, 0));
        jBtnClearFilters.setText("Clear Filters");
        jBtnClearFilters.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnClearFiltersActionPerformed(evt);
            }
        });

        jBtnEditVehicle.setBackground(new java.awt.Color(0, 255, 102));
        jBtnEditVehicle.setText("Edit Selected");
        jBtnEditVehicle.setEnabled(false);
        jBtnEditVehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnEditVehicleActionPerformed(evt);
            }
        });

        jBtnAddVehicle.setBackground(new java.awt.Color(51, 153, 255));
        jBtnAddVehicle.setText("Add Vehicle");
        jBtnAddVehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddVehicleActionPerformed(evt);
            }
        });

        jBtnDeleteVehicle.setBackground(new java.awt.Color(255, 51, 51));
        jBtnDeleteVehicle.setText("Delete Selected");
        jBtnDeleteVehicle.setEnabled(false);
        jBtnDeleteVehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnDeleteVehicleActionPerformed(evt);
            }
        });

        jTextOwnerLPNSearch.setBackground(new java.awt.Color(255, 255, 255));

        jLabelOwnerLPNSearch.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelOwnerLPNSearch.setText("Owner/LPN:");

        jTextPhoneSearch.setBackground(new java.awt.Color(255, 255, 255));
        jTextPhoneSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                searchPhoneInputFilter(evt);
            }
        });

        jLabelPhoneSearch.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelPhoneSearch.setText("Phone:");

        jComboReasonListSearch.setBackground(new java.awt.Color(255, 255, 255));
        jComboReasonListSearch.setForeground(new java.awt.Color(0, 0, 0));
        jComboReasonListSearch.setModel(RefreshReasonList());
        jComboReasonListSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboReasonListSearchActionPerformed(evt);
            }
        });

        jLabelReasonListSearch.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelReasonListSearch.setText("Reason:");

        jComboMakeSearch.setBackground(new java.awt.Color(255, 255, 255));
        jComboMakeSearch.setForeground(new java.awt.Color(0, 0, 0));
        jComboMakeSearch.setModel(RefreshMakeList());
        jComboMakeSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboMakeSearchActionPerformed(evt);
            }
        });

        jLabelMakeListSearch.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelMakeListSearch.setText("Make:");

        jComboModelListSearch.setBackground(new java.awt.Color(255, 255, 255));
        jComboModelListSearch.setForeground(new java.awt.Color(0, 0, 0));
        jComboModelListSearch.setModel(RefreshJComboModelListSearch(jComboMakeSearch));

        jLabelModelListSearch.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelModelListSearch.setText("Model:");

        jComboColorListSearch.setBackground(new java.awt.Color(255, 255, 255));
        jComboColorListSearch.setForeground(new java.awt.Color(0, 0, 0));
        jComboColorListSearch.setModel(RefreshColorList());

        jLabelColorListSearch.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelColorListSearch.setText("Color");

        jLabelYearListSearch.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelYearListSearch.setText("Year");

        jComboYearListSearch.setBackground(new java.awt.Color(255, 255, 255));
        jComboYearListSearch.setForeground(new java.awt.Color(0, 0, 0));
        jComboYearListSearch.setModel(RefreshYearList());

        javax.swing.GroupLayout jPanelFindVehiclesLayout = new javax.swing.GroupLayout(jPanelFindVehicles);
        jPanelFindVehicles.setLayout(jPanelFindVehiclesLayout);
        jPanelFindVehiclesLayout.setHorizontalGroup(
            jPanelFindVehiclesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFindVehiclesLayout.createSequentialGroup()
                .addGroup(jPanelFindVehiclesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelFindVehiclesLayout.createSequentialGroup()
                        .addComponent(jLabelFindVehiclesHeader)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanelFindVehiclesLayout.createSequentialGroup()
                        .addComponent(jLabelMakeListSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboMakeSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelModelListSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboModelListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(jLabelColorListSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboColorListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelYearListSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboYearListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanelFindVehiclesLayout.createSequentialGroup()
                        .addComponent(jLabelOwnerLPNSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextOwnerLPNSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 113, Short.MAX_VALUE)
                        .addComponent(jLabelPhoneSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextPhoneSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(119, 119, 119)
                        .addComponent(jLabelReasonListSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboReasonListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPaneVehicleSearch)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelFindVehiclesLayout.createSequentialGroup()
                        .addComponent(jBtnSearchVehicles, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnClearFilters)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBtnAddVehicle)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnEditVehicle)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnDeleteVehicle)))
                .addContainerGap())
        );
        jPanelFindVehiclesLayout.setVerticalGroup(
            jPanelFindVehiclesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFindVehiclesLayout.createSequentialGroup()
                .addComponent(jLabelFindVehiclesHeader)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelFindVehiclesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextOwnerLPNSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextPhoneSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboReasonListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelReasonListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPhoneSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelOwnerLPNSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelFindVehiclesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboMakeSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelMakeListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboModelListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelModelListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboYearListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelYearListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboColorListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelColorListSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(jPanelFindVehiclesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBtnSearchVehicles, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnClearFilters, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnAddVehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnDeleteVehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnEditVehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPaneVehicleSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 725, Short.MAX_VALUE))
        );

        jLabelReasonListSearch.getAccessibleContext().setAccessibleName("jReasonListSearchLabel");

        jPanelMain.add(jPanelFindVehicles, "card7");

        jLabelAddEditVehicleHeader.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabelAddEditVehicleHeader.setLabelFor(jLabelOwnerInformation);
        jLabelAddEditVehicleHeader.setText("Add / Edit Vehicle");

        jLabelReason_Vehicle.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelReason_Vehicle.setText("Reason:");

        jComboReasonList_Vehicle.setBackground(new java.awt.Color(255, 255, 255));
        jComboReasonList_Vehicle.setForeground(new java.awt.Color(0, 0, 0));
        jComboReasonList_Vehicle.setModel(RefreshReasonList());
        jComboReasonList_Vehicle.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jComboReasonList_VehicleFocusLost(evt);
            }
        });
        jComboReasonList_Vehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboReasonList_VehicleActionPerformed(evt);
            }
        });

        jLabelOwnerInformation.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        jLabelOwnerInformation.setLabelFor(jLabelOwnerInformation);
        jLabelOwnerInformation.setText("Required Information");

        jLabelOwner_Vehicle.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelOwner_Vehicle.setText("Owner:");

        jTextOwner_Vehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextOwner_VehicleActionPerformed(evt);
            }
        });
        jTextOwner_Vehicle.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextOwner_VehicleKeyTyped(evt);
            }
        });

        jLabelPhoneNumber_Vehicle.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelPhoneNumber_Vehicle.setText("Phone Number:");

        jTextPhoneNumber_Vehicle.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                addVehiclePhoneNumberFilter(evt);
            }
        });

        jLabelVehicleInformation.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        jLabelVehicleInformation.setLabelFor(jLabelOwnerInformation);
        jLabelVehicleInformation.setText("Additional Information");

        jLabelMake_Vehicle.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelMake_Vehicle.setText("Make:");

        jComboMake_Vehicle.setBackground(new java.awt.Color(255, 255, 255));
        jComboMake_Vehicle.setForeground(new java.awt.Color(0, 0, 0));
        jComboMake_Vehicle.setModel(RefreshMakeList());
        jComboMake_Vehicle.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jComboMake_VehicleFocusLost(evt);
            }
        });
        jComboMake_Vehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboMake_VehicleActionPerformed(evt);
            }
        });

        jLabelModel_Vehicle.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelModel_Vehicle.setText("Model:");

        jComboModel_Vehicle.setBackground(new java.awt.Color(255, 255, 255));
        jComboModel_Vehicle.setForeground(new java.awt.Color(0, 0, 0));
        jComboModel_Vehicle.setModel(RefreshJComboModelListSearch(jComboMake_Vehicle));
        jComboModel_Vehicle.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jComboModel_VehicleFocusLost(evt);
            }
        });
        jComboModel_Vehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboModel_VehicleActionPerformed(evt);
            }
        });

        jLabelColor_Vehicle.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelColor_Vehicle.setText("Color:");

        jTextColor_Vehicle.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextColor_VehicleKeyTyped(evt);
            }
        });

        jLabelYearListSearch1.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelYearListSearch1.setText("Year:");

        jTextYear_Vehicle.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextYear_VehicleKeyTyped(evt);
            }
        });

        jBtnSaveAddNewVehicle.setBackground(new java.awt.Color(51, 153, 255));
        jBtnSaveAddNewVehicle.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        jBtnSaveAddNewVehicle.setText("Save & Add New");
        jBtnSaveAddNewVehicle.setEnabled(false);
        jBtnSaveAddNewVehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnSaveAddNewVehicleActionPerformed(evt);
            }
        });

        jLabelLicensePlate_Vehicle.setFont(new java.awt.Font("sansserif", 0, 18)); // NOI18N
        jLabelLicensePlate_Vehicle.setText("License Plate Number:");

        jTextLicensePlate_Vehicle.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextLicensePlate_VehicleFocusLost(evt);
            }
        });
        jTextLicensePlate_Vehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextLicensePlate_VehicleActionPerformed(evt);
            }
        });
        jTextLicensePlate_Vehicle.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextLicensePlate_VehicleKeyTyped(evt);
            }
        });

        jBtnBackVehicle.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        jBtnBackVehicle.setText("Back to Search");
        jBtnBackVehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnBackVehicleActionPerformed(evt);
            }
        });

        jLabelSaveMessage.setText("Save Successful");

        jButtonQuickAddReason.setBackground(new java.awt.Color(51, 153, 255));
        jButtonQuickAddReason.setText("Add");
        jButtonQuickAddReason.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonQuickAddReasonActionPerformed(evt);
            }
        });

        jButtonQuickAddModel.setBackground(new java.awt.Color(51, 153, 255));
        jButtonQuickAddModel.setText("Add");
        jButtonQuickAddModel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonQuickAddModelActionPerformed(evt);
            }
        });

        jButtonQuickAddMake.setBackground(new java.awt.Color(51, 153, 255));
        jButtonQuickAddMake.setText("Add");
        jButtonQuickAddMake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonQuickAddMakeActionPerformed(evt);
            }
        });

        jBtnSaveVehicle.setBackground(new java.awt.Color(0, 255, 102));
        jBtnSaveVehicle.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        jBtnSaveVehicle.setText("Save");
        jBtnSaveVehicle.setEnabled(false);
        jBtnSaveVehicle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnSaveVehicleActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 51, 51));
        jLabel1.setText("*");

        jLabel2.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 51, 51));
        jLabel2.setText("*");

        jLabel3.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 51, 51));
        jLabel3.setText("*");

        jLabel4.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 51, 51));
        jLabel4.setText("*");

        javax.swing.GroupLayout jPanelAddEditVehicleLayout = new javax.swing.GroupLayout(jPanelAddEditVehicle);
        jPanelAddEditVehicle.setLayout(jPanelAddEditVehicleLayout);
        jPanelAddEditVehicleLayout.setHorizontalGroup(
            jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabelVehicleInformation))
                    .addComponent(jLabelAddEditVehicleHeader))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                        .addComponent(jBtnBackVehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jBtnSaveVehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jBtnSaveAddNewVehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabelSaveMessage)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                        .addComponent(jLabelOwnerInformation)
                        .addContainerGap(799, Short.MAX_VALUE))
                    .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                        .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextLicensePlate_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                                .addComponent(jLabelMake_Vehicle)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                                .addComponent(jComboMake_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButtonQuickAddMake))
                            .addComponent(jTextOwner_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelOwner_Vehicle)
                            .addComponent(jLabelPhoneNumber_Vehicle)
                            .addComponent(jTextPhoneNumber_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                                .addComponent(jLabelLicensePlate_Vehicle)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel1)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                                .addComponent(jLabelModel_Vehicle)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3))
                            .addComponent(jLabelColor_Vehicle)
                            .addComponent(jLabelYearListSearch1)
                            .addComponent(jTextColor_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextYear_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                                .addComponent(jLabelReason_Vehicle)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2))
                            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                                .addComponent(jComboModel_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButtonQuickAddModel))
                            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                                .addComponent(jComboReasonList_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButtonQuickAddReason)))
                        .addGap(18, 18, 18))))
        );
        jPanelAddEditVehicleLayout.setVerticalGroup(
            jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                .addComponent(jLabelAddEditVehicleHeader)
                .addGap(13, 13, 13)
                .addComponent(jLabelOwnerInformation)
                .addGap(18, 18, 18)
                .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                        .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                                .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabelLicensePlate_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel1))
                                .addGap(52, 52, 52))
                            .addComponent(jTextLicensePlate_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelMake_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboMake_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonQuickAddMake))
                        .addGap(16, 16, 16)
                        .addComponent(jLabelVehicleInformation)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelOwner_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextOwner_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(jLabelPhoneNumber_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextPhoneNumber_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                        .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelReason_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboReasonList_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonQuickAddReason))
                        .addGap(29, 29, 29)
                        .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelModel_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboModel_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonQuickAddModel))
                        .addGap(72, 72, 72)
                        .addComponent(jLabelColor_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextColor_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(jLabelYearListSearch1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextYear_Vehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jBtnBackVehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanelAddEditVehicleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jBtnSaveAddNewVehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnSaveVehicle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanelAddEditVehicleLayout.createSequentialGroup()
                            .addGap(22, 22, 22)
                            .addComponent(jLabelSaveMessage))))
                .addContainerGap(316, Short.MAX_VALUE))
        );

        jPanelMain.add(jPanelAddEditVehicle, "card5");
        jPanelAddEditVehicle.getAccessibleContext().setAccessibleName("Add / Edit Vehicle");

        jLabelReasonsHeader.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabelReasonsHeader.setLabelFor(jLabelReasonsHeader);
        jLabelReasonsHeader.setText("Manage Interest Reasons");

        jBtnSearchReasons.setBackground(new java.awt.Color(204, 204, 204));
        jBtnSearchReasons.setForeground(new java.awt.Color(0, 0, 0));
        jBtnSearchReasons.setText("Search");
        jBtnSearchReasons.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnSearchReasonsActionPerformed(evt);
            }
        });

        jBtnClearReasonsFilter.setBackground(new java.awt.Color(255, 255, 255));
        jBtnClearReasonsFilter.setForeground(new java.awt.Color(0, 0, 0));
        jBtnClearReasonsFilter.setText("Clear Filter");
        jBtnClearReasonsFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnClearReasonsFilterActionPerformed(evt);
            }
        });

        jScrollPaneReasonsSearch.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N

        jTableReasons.setAutoCreateRowSorter(true);
        jTableReasons.setModel(new javax.swing.table.DefaultTableModel(
            _controller.getAllReasonsForInterest(),
            new String[] { "Reason", "Description" }
        ));
        jTableReasons.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTableReasons.setEditingColumn(0);
        jTableReasons.setEditingRow(0);
        jTableReasons.setName("Vehicles"); // NOI18N
        jTableReasons.setRowHeight(30);
        jTableReasons.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTableReasons.setShowGrid(true);
        jTableReasons.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableReasonsMouseClicked(evt);
            }
        });
        jScrollPaneReasonsSearch.setViewportView(jTableReasons);

        jBtnAddReason.setBackground(new java.awt.Color(51, 153, 255));
        jBtnAddReason.setText("Add Reason");
        jBtnAddReason.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddReasonActionPerformed(evt);
            }
        });

        jBtnDeleteReason.setBackground(new java.awt.Color(255, 51, 51));
        jBtnDeleteReason.setText("Delete Selected");
        jBtnDeleteReason.setEnabled(false);
        jBtnDeleteReason.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnDeleteReasonActionPerformed(evt);
            }
        });

        jBtnEditReason.setBackground(new java.awt.Color(0, 255, 102));
        jBtnEditReason.setText("Edit Reason");
        jBtnEditReason.setEnabled(false);
        jBtnEditReason.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnEditReasonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelReasonsListLayout = new javax.swing.GroupLayout(jPanelReasonsList);
        jPanelReasonsList.setLayout(jPanelReasonsListLayout);
        jPanelReasonsListLayout.setHorizontalGroup(
            jPanelReasonsListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelReasonsListLayout.createSequentialGroup()
                .addComponent(jLabelReasonsHeader)
                .addGap(0, 524, Short.MAX_VALUE))
            .addComponent(jScrollPaneReasonsSearch)
            .addGroup(jPanelReasonsListLayout.createSequentialGroup()
                .addComponent(jTextReasonSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBtnSearchReasons, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBtnClearReasonsFilter)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jBtnAddReason)
                .addGap(18, 18, 18)
                .addComponent(jBtnEditReason)
                .addGap(18, 18, 18)
                .addComponent(jBtnDeleteReason))
        );
        jPanelReasonsListLayout.setVerticalGroup(
            jPanelReasonsListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelReasonsListLayout.createSequentialGroup()
                .addComponent(jLabelReasonsHeader)
                .addGap(48, 48, 48)
                .addGroup(jPanelReasonsListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextReasonSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnSearchReasons, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnClearReasonsFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnAddReason, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnDeleteReason, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnEditReason, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPaneReasonsSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 799, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanelMain.add(jPanelReasonsList, "card4");

        jPanelMakesList.setPreferredSize(new java.awt.Dimension(720, 71));

        jLabelMakesHeader.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabelMakesHeader.setText("Manage Makes");
        jLabelMakesHeader.setMaximumSize(new java.awt.Dimension(156, 64));
        jLabelMakesHeader.setMinimumSize(new java.awt.Dimension(156, 64));
        jLabelMakesHeader.setPreferredSize(new java.awt.Dimension(156, 64));

        jScrollPaneMakesSearch.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N

        jTableMakes.setAutoCreateRowSorter(true);
        jTableMakes.setModel(new javax.swing.table.DefaultTableModel(
            Stream.of(_controller.allVehicleMakeKey()).map(s -> new String[]{s}).toArray(String[][]::new),
            new String[] { "Make" }
        ));
        jTableMakes.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTableMakes.setEditingColumn(0);
        jTableMakes.setEditingRow(0);
        jTableMakes.setName("Vehicles"); // NOI18N
        jTableMakes.setRowHeight(30);
        jTableMakes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTableMakes.setShowGrid(true);
        jTableMakes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableMakesMouseClicked(evt);
            }
        });
        jScrollPaneMakesSearch.setViewportView(jTableMakes);

        jBtnSearchMakes.setBackground(new java.awt.Color(204, 204, 204));
        jBtnSearchMakes.setForeground(new java.awt.Color(0, 0, 0));
        jBtnSearchMakes.setText("Search");
        jBtnSearchMakes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnSearchMakesActionPerformed(evt);
            }
        });

        jBtnClearMakesFilter.setBackground(new java.awt.Color(255, 255, 255));
        jBtnClearMakesFilter.setForeground(new java.awt.Color(0, 0, 0));
        jBtnClearMakesFilter.setText("Clear Filter");
        jBtnClearMakesFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnClearMakesFilterActionPerformed(evt);
            }
        });

        jBtnAddMake.setBackground(new java.awt.Color(51, 153, 255));
        jBtnAddMake.setText("Add Make");
        jBtnAddMake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddMakeActionPerformed(evt);
            }
        });

        jBtnDeleteMake.setBackground(new java.awt.Color(255, 51, 51));
        jBtnDeleteMake.setText("Delete Selected");
        jBtnDeleteMake.setEnabled(false);
        jBtnDeleteMake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnDeleteMakeActionPerformed(evt);
            }
        });

        jBtnEditMake.setBackground(new java.awt.Color(0, 255, 102));
        jBtnEditMake.setText("Edit Make");
        jBtnEditMake.setEnabled(false);
        jBtnEditMake.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnEditMakeActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelMakesListLayout = new javax.swing.GroupLayout(jPanelMakesList);
        jPanelMakesList.setLayout(jPanelMakesListLayout);
        jPanelMakesListLayout.setHorizontalGroup(
            jPanelMakesListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMakesListLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelMakesListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPaneMakesSearch)
                    .addGroup(jPanelMakesListLayout.createSequentialGroup()
                        .addComponent(jTextMakeSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnSearchMakes, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnClearMakesFilter)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 316, Short.MAX_VALUE)
                        .addComponent(jBtnAddMake)
                        .addGap(20, 20, 20)
                        .addComponent(jBtnEditMake)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnDeleteMake)))
                .addContainerGap())
            .addGroup(jPanelMakesListLayout.createSequentialGroup()
                .addComponent(jLabelMakesHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanelMakesListLayout.setVerticalGroup(
            jPanelMakesListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMakesListLayout.createSequentialGroup()
                .addComponent(jLabelMakesHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addGroup(jPanelMakesListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextMakeSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnSearchMakes, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnClearMakesFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnAddMake, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnDeleteMake, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnEditMake, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPaneMakesSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 799, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanelMain.add(jPanelMakesList, "card2");

        jLabelModelsHeader.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabelModelsHeader.setLabelFor(jPanelModelsList);
        jLabelModelsHeader.setText("Manage Models");

        jScrollPaneModelsSearch.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N

        jTableModels.setAutoCreateRowSorter(true);
        jTableModels.setModel(new javax.swing.table.DefaultTableModel(
            _controller.allVehicleModel(),
            new String[] { "Model", "Make" }
        ));
        jTableModels.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTableModels.setEditingColumn(0);
        jTableModels.setEditingRow(0);
        jTableModels.setName("Vehicles"); // NOI18N
        jTableModels.setRowHeight(30);
        jTableModels.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTableModels.setShowGrid(true);
        jTableModels.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableModelsMouseClicked(evt);
            }
        });
        jScrollPaneModelsSearch.setViewportView(jTableModels);

        jBtnSearchModels.setBackground(new java.awt.Color(204, 204, 204));
        jBtnSearchModels.setForeground(new java.awt.Color(0, 0, 0));
        jBtnSearchModels.setText("Search");
        jBtnSearchModels.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnSearchModelsActionPerformed(evt);
            }
        });

        jBtnClearModelsFilter.setBackground(new java.awt.Color(255, 255, 255));
        jBtnClearModelsFilter.setForeground(new java.awt.Color(0, 0, 0));
        jBtnClearModelsFilter.setText("Clear Filter");
        jBtnClearModelsFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnClearModelsFilterActionPerformed(evt);
            }
        });

        jBtnAddModel.setBackground(new java.awt.Color(51, 153, 255));
        jBtnAddModel.setText("Add Model");
        jBtnAddModel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddModelActionPerformed(evt);
            }
        });

        jBtnDeleteModel.setBackground(new java.awt.Color(255, 51, 51));
        jBtnDeleteModel.setText("Delete Selected");
        jBtnDeleteModel.setEnabled(false);
        jBtnDeleteModel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnDeleteModelActionPerformed(evt);
            }
        });

        jBtnEditModel.setBackground(new java.awt.Color(0, 255, 102));
        jBtnEditModel.setText("Edit Model");
        jBtnEditModel.setEnabled(false);
        jBtnEditModel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnEditModelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelModelsListLayout = new javax.swing.GroupLayout(jPanelModelsList);
        jPanelModelsList.setLayout(jPanelModelsListLayout);
        jPanelModelsListLayout.setHorizontalGroup(
            jPanelModelsListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelModelsListLayout.createSequentialGroup()
                .addComponent(jLabelModelsHeader)
                .addGap(0, 728, Short.MAX_VALUE))
            .addGroup(jPanelModelsListLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelModelsListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPaneModelsSearch)
                    .addGroup(jPanelModelsListLayout.createSequentialGroup()
                        .addComponent(jTextModelSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnSearchModels, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnClearModelsFilter)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBtnAddModel)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnEditModel)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnDeleteModel)))
                .addContainerGap())
        );
        jPanelModelsListLayout.setVerticalGroup(
            jPanelModelsListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelModelsListLayout.createSequentialGroup()
                .addComponent(jLabelModelsHeader)
                .addGap(48, 48, 48)
                .addGroup(jPanelModelsListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextModelSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnSearchModels, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnClearModelsFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnAddModel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnDeleteModel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnEditModel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPaneModelsSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 799, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanelMain.add(jPanelModelsList, "card3");

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setViewportView(null);
        jPanelMain.add(jScrollPane1, "card6");

        getContentPane().add(jPanelMain, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 0, 1090, 960));

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        getContentPane().add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 0, 10, 1080));

        jBtnSearchVehiclesSidebar.setText("Search Vehicles");
        jBtnSearchVehiclesSidebar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnSearchVehiclesSidebarActionPerformed(evt);
            }
        });

        jBtnAddVehicleSidebar.setText("Add Vehicle");
        jBtnAddVehicleSidebar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddVehicleSidebarActionPerformed(evt);
            }
        });

        jBtnReasonsSidebar.setText("Reasons");
        jBtnReasonsSidebar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnReasonsSidebarActionPerformed(evt);
            }
        });

        jBtnMakesSidebar.setText("Makes");
        jBtnMakesSidebar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnMakesSidebarActionPerformed(evt);
            }
        });

        jBtnModelsSidebar.setText("Models");
        jBtnModelsSidebar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnModelsSidebarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelSidebarLayout = new javax.swing.GroupLayout(jPanelSidebar);
        jPanelSidebar.setLayout(jPanelSidebarLayout);
        jPanelSidebarLayout.setHorizontalGroup(
            jPanelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelSidebarLayout.createSequentialGroup()
                .addContainerGap(59, Short.MAX_VALUE)
                .addGroup(jPanelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jBtnAddVehicleSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnModelsSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnMakesSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnReasonsSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnSearchVehiclesSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(46, 46, 46))
        );
        jPanelSidebarLayout.setVerticalGroup(
            jPanelSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelSidebarLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jBtnSearchVehiclesSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBtnAddVehicleSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBtnReasonsSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBtnMakesSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBtnModelsSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(681, Short.MAX_VALUE))
        );

        getContentPane().add(jPanelSidebar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 980));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jBtnMakesSidebarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnMakesSidebarActionPerformed
        // TODO add your handling code here:
        jPanelAddEditVehicle.setVisible(false);
        jPanelModelsList.setVisible(false);
        jPanelMakesList.setVisible(true);
        jPanelReasonsList.setVisible(false);
        jPanelFindVehicles.setVisible(false);
        jScrollPane1.setVisible(false);
        RefreshMakesTable();
    }//GEN-LAST:event_jBtnMakesSidebarActionPerformed

    private void jBtnSearchVehiclesSidebarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnSearchVehiclesSidebarActionPerformed
        jPanelAddEditVehicle.setVisible(false);
        jPanelModelsList.setVisible(false);
        jPanelMakesList.setVisible(false);
        jPanelReasonsList.setVisible(false);
        jPanelFindVehicles.setVisible(true);
        jScrollPane1.setVisible(true);
        RefreshSearchControls();
    }//GEN-LAST:event_jBtnSearchVehiclesSidebarActionPerformed

    private void jBtnModelsSidebarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnModelsSidebarActionPerformed
        // TODO add your handling code here:
        jPanelAddEditVehicle.setVisible(false);
        jPanelModelsList.setVisible(true);
        jPanelMakesList.setVisible(false);
        jPanelReasonsList.setVisible(false);
        jPanelFindVehicles.setVisible(false);
        jScrollPane1.setVisible(false);
        RefreshModelsTable();
    }//GEN-LAST:event_jBtnModelsSidebarActionPerformed

    private void jBtnReasonsSidebarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnReasonsSidebarActionPerformed
        // TODO add your handling code here:
        jPanelAddEditVehicle.setVisible(false);
        jPanelModelsList.setVisible(false);
        jPanelMakesList.setVisible(false);
        jPanelReasonsList.setVisible(true);
        jPanelFindVehicles.setVisible(false);
        jScrollPane1.setVisible(false);
        RefreshReasonsTable();
    }//GEN-LAST:event_jBtnReasonsSidebarActionPerformed

    private void jBtnClearFiltersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnClearFiltersActionPerformed
        jComboColorListSearch.setSelectedIndex(0);
        jComboMakeSearch.setSelectedIndex(0);
        jComboModelListSearch.setSelectedIndex(0);
        jComboReasonListSearch.setSelectedIndex(0);
        jComboYearListSearch.setSelectedIndex(0);
        jTextOwnerLPNSearch.setText("");
        jTextPhoneSearch.setText("");
        RefreshFindVehiclesTable();
        EnableEditDelete(-1, jBtnEditVehicle, jBtnDeleteVehicle);
    }//GEN-LAST:event_jBtnClearFiltersActionPerformed

    private void jBtnDeleteVehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnDeleteVehicleActionPerformed
        int rowIndex = jTableVehicles.getSelectedRow();
        ConfirmationModal confirm = new ConfirmationModal(this, _controller, _controller.VEHICLE, jTableVehicles.getValueAt(rowIndex, 0).toString(), true);
        CenterModal(confirm);
        confirm.setVisible(true);
    }//GEN-LAST:event_jBtnDeleteVehicleActionPerformed

    private void jComboMakeSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboMakeSearchActionPerformed
        //re-populate make combo box
        jComboModelListSearch.setModel(RefreshJComboModelListSearch(jComboMakeSearch));
    }//GEN-LAST:event_jComboMakeSearchActionPerformed

    private void jBtnClearMakesFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnClearMakesFilterActionPerformed
        jTextMakeSearch.setText("");
        RefreshMakesTable();
    }//GEN-LAST:event_jBtnClearMakesFilterActionPerformed

    private void jBtnDeleteMakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnDeleteMakeActionPerformed
        int rowIndex = jTableMakes.getSelectedRow();
        ConfirmationModal confirm = new ConfirmationModal(this, _controller, _controller.MAKE, jTableMakes.getValueAt(rowIndex, 0).toString(), true);
        CenterModal(confirm);
        confirm.setVisible(true);
    }//GEN-LAST:event_jBtnDeleteMakeActionPerformed

    private void jBtnAddMakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddMakeActionPerformed
        OpenAddEditMakeModal(true);
    }//GEN-LAST:event_jBtnAddMakeActionPerformed

    private void jBtnAddVehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddVehicleActionPerformed
        ClearAddEditVehicleForm();
        jPanelAddEditVehicle.setVisible(true);
        jPanelModelsList.setVisible(false);
        jPanelMakesList.setVisible(false);
        jPanelReasonsList.setVisible(false);
        jPanelFindVehicles.setVisible(false);
        jScrollPane1.setVisible(false);
    }//GEN-LAST:event_jBtnAddVehicleActionPerformed

    private void jBtnClearModelsFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnClearModelsFilterActionPerformed
        jTextModelSearch.setText("");
        RefreshModelsTable();
    }//GEN-LAST:event_jBtnClearModelsFilterActionPerformed

    private void jBtnAddModelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddModelActionPerformed
        OpenAddEditModelModal(true);
    }//GEN-LAST:event_jBtnAddModelActionPerformed

    private void jBtnDeleteModelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnDeleteModelActionPerformed
        int rowIndex = jTableModels.getSelectedRow();
        ConfirmationModal confirm = new ConfirmationModal(this, _controller, _controller.MODEL, jTableModels.getValueAt(rowIndex, 0).toString(), true);
        CenterModal(confirm);
        confirm.setVisible(true);
    }//GEN-LAST:event_jBtnDeleteModelActionPerformed

    private void jBtnClearReasonsFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnClearReasonsFilterActionPerformed
        jTextReasonSearch.setText("");
        RefreshReasonsTable();
    }//GEN-LAST:event_jBtnClearReasonsFilterActionPerformed

    private void jBtnAddReasonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddReasonActionPerformed
        OpenAddEditReasonModal(true);
    }//GEN-LAST:event_jBtnAddReasonActionPerformed

    private void jBtnDeleteReasonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnDeleteReasonActionPerformed
        int rowIndex = jTableReasons.getSelectedRow();
        ConfirmationModal confirm = new ConfirmationModal(this, _controller, _controller.REASON, jTableReasons.getValueAt(rowIndex, 0).toString(), true);
        CenterModal(confirm);
        confirm.setVisible(true);
    }//GEN-LAST:event_jBtnDeleteReasonActionPerformed

    private void jComboReasonListSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboReasonListSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboReasonListSearchActionPerformed

    private void jBtnEditVehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnEditVehicleActionPerformed
        jLabelAddEditVehicleHeader.setText("Edit Vehicle");
        LoadAddEditFormData();
        jPanelAddEditVehicle.setVisible(true);
        jPanelModelsList.setVisible(false);
        jPanelMakesList.setVisible(false);
        jPanelReasonsList.setVisible(false);
        jPanelFindVehicles.setVisible(false);
        jScrollPane1.setVisible(false);
    }//GEN-LAST:event_jBtnEditVehicleActionPerformed

    private void jTableVehiclesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableVehiclesMouseClicked
        EnableEditDelete(jTableVehicles.getSelectedRow(), jBtnEditVehicle, jBtnDeleteVehicle);
    }//GEN-LAST:event_jTableVehiclesMouseClicked

    private void jBtnEditMakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnEditMakeActionPerformed
        OpenAddEditMakeModal(false);
    }//GEN-LAST:event_jBtnEditMakeActionPerformed

    private void jBtnEditModelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnEditModelActionPerformed
        OpenAddEditModelModal(false);
    }//GEN-LAST:event_jBtnEditModelActionPerformed

    private void jBtnEditReasonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnEditReasonActionPerformed
        OpenAddEditReasonModal(false);
    }//GEN-LAST:event_jBtnEditReasonActionPerformed

    private void jTableReasonsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableReasonsMouseClicked
        if(IsObjectInUse(jTableReasons.getValueAt(jTableReasons.getSelectedRow(),0).toString(), 1)) {
            EnableEditDelete(jTableReasons.getSelectedRow(), jBtnEditReason, null);
            jBtnDeleteReason.setEnabled(false);
        }
        else {
            EnableEditDelete(jTableReasons.getSelectedRow(), jBtnEditReason, jBtnDeleteReason);
        }
    }//GEN-LAST:event_jTableReasonsMouseClicked

    private void jTableModelsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableModelsMouseClicked
        if(IsObjectInUse(jTableModels.getValueAt(jTableModels.getSelectedRow(),0).toString(), 3)) {
            EnableEditDelete(jTableModels.getSelectedRow(), jBtnEditModel, null);
            jBtnDeleteModel.setEnabled(false);
        }
        else {
            EnableEditDelete(jTableModels.getSelectedRow(), jBtnEditModel, jBtnDeleteModel);
        }
    }//GEN-LAST:event_jTableModelsMouseClicked

    private void jTableMakesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableMakesMouseClicked
        if(IsMakeInUse(jTableMakes.getValueAt(jTableMakes.getSelectedRow(),0).toString(), 1)) {
            EnableEditDelete(jTableMakes.getSelectedRow(), jBtnEditMake, null);
            jBtnDeleteMake.setEnabled(false);
        }
        else {
            EnableEditDelete(jTableMakes.getSelectedRow(), jBtnEditMake, jBtnDeleteMake);
        }
    }//GEN-LAST:event_jTableMakesMouseClicked

    private void jBtnAddVehicleSidebarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddVehicleSidebarActionPerformed
        ClearAddEditVehicleForm();
        jPanelAddEditVehicle.setVisible(true);
        jPanelModelsList.setVisible(false);
        jPanelMakesList.setVisible(false);
        jPanelReasonsList.setVisible(false);
        jPanelFindVehicles.setVisible(false);
        jScrollPane1.setVisible(false);
        
    }//GEN-LAST:event_jBtnAddVehicleSidebarActionPerformed

    private void jComboReasonList_VehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboReasonList_VehicleActionPerformed
        EnableDisableSaveVehicle();
    }//GEN-LAST:event_jComboReasonList_VehicleActionPerformed

    private void jComboMake_VehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboMake_VehicleActionPerformed
        jComboModel_Vehicle.setModel(RefreshJComboModelListSearch(jComboMake_Vehicle));
        EnableDisableSaveVehicle();
    }//GEN-LAST:event_jComboMake_VehicleActionPerformed

    private void jTextOwner_VehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextOwner_VehicleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextOwner_VehicleActionPerformed

    private void jBtnSaveAddNewVehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnSaveAddNewVehicleActionPerformed
        String licensePlate =  jTextLicensePlate_Vehicle.getText();
        String model = jComboModel_Vehicle.getSelectedItem().toString();
        String reason = jComboReasonList_Vehicle.getSelectedItem().toString();
        String make = jComboMake_Vehicle.getSelectedItem().toString();
        String ownersName = jTextOwner_Vehicle.getText();
        String ownersPhone = jTextPhoneNumber_Vehicle.getText();
        String color = jTextColor_Vehicle.getText();
        String veh_year = jTextYear_Vehicle.getText();
        
        boolean success;
        if(jLabelAddEditVehicleHeader.getText().contains("Edit")){
            //update
            success = _controller.updateVehicleOfInterest(licensePlate, reason, make, model, veh_year, color, ownersName, ownersPhone);
        }
        else{
            //save new
            success = _controller.createVehicleOfInterest(licensePlate, reason, make, model, veh_year, color, ownersName, ownersPhone);
        }
        
        if(success) {
            jLabelSaveMessage.setText("Vehicle saved.");
            ClearAddEditVehicleForm();
        }
        else {
            jLabelSaveMessage.setText("An error has occured.");
        }
        jLabelSaveMessage.setVisible(true);
    }//GEN-LAST:event_jBtnSaveAddNewVehicleActionPerformed

    private void searchPhoneInputFilter(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchPhoneInputFilter
        char c = evt.getKeyChar();
        if(!Character.isDigit(c)){
            evt.consume();
        }
        if(jTextPhoneSearch.getText().length() >= 10){
            evt.consume();
        }
    }//GEN-LAST:event_searchPhoneInputFilter

    private void addVehiclePhoneNumberFilter(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_addVehiclePhoneNumberFilter
        char c = evt.getKeyChar();
        if(!Character.isDigit(c)){
            evt.consume();
        }
        if(jTextPhoneNumber_Vehicle.getText().length() >= 10){
            evt.consume();
        }
    }//GEN-LAST:event_addVehiclePhoneNumberFilter

    private void jTextYear_VehicleKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextYear_VehicleKeyTyped
        char c = evt.getKeyChar();
        if(!Character.isDigit(c)){
            evt.consume();
        }
        if(jTextYear_Vehicle.getText().length() >= 4){
            evt.consume();
        }
    }//GEN-LAST:event_jTextYear_VehicleKeyTyped

    private void jTextColor_VehicleKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextColor_VehicleKeyTyped
        if(jTextColor_Vehicle.getText().length() >= 10){
            evt.consume();
        }
    }//GEN-LAST:event_jTextColor_VehicleKeyTyped

    private void jTextOwner_VehicleKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextOwner_VehicleKeyTyped
        if(jTextOwner_Vehicle.getText().length() >= 30){
            evt.consume();
        }
    }//GEN-LAST:event_jTextOwner_VehicleKeyTyped

    private void jTextLicensePlate_VehicleKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextLicensePlate_VehicleKeyTyped
        if(jTextLicensePlate_Vehicle.getText().length() >= 20){
            evt.consume();
        }
    }//GEN-LAST:event_jTextLicensePlate_VehicleKeyTyped

    private void jBtnSearchVehiclesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnSearchVehiclesActionPerformed
        Map<String, String> parameters = new HashMap<String, String>();
        String owners_lpn = jTextOwnerLPNSearch.getText().toLowerCase();
        String owners_phone = jTextPhoneSearch.getText().toLowerCase();
        String reason = jComboReasonListSearch.getSelectedItem().toString().toLowerCase();
        int reasonIdx = jComboReasonListSearch.getSelectedIndex();
        String make = jComboMakeSearch.getSelectedItem().toString().toLowerCase();
        int makeIdx = jComboMakeSearch.getSelectedIndex();
        String model = jComboModelListSearch.getSelectedItem().toString().toLowerCase();
        int modelIdx = jComboModelListSearch.getSelectedIndex();
        String color = jComboColorListSearch.getSelectedItem().toString().toLowerCase();
        int colorIdx = jComboColorListSearch.getSelectedIndex();
        String year = jComboYearListSearch.getSelectedItem().toString().toLowerCase();
        int yearIdx = jComboYearListSearch.getSelectedIndex();
        
        if(!owners_lpn.isEmpty() && !owners_lpn.isBlank()){
            parameters.put("owners_name", "%"+owners_lpn+"%");
        }
        if(!owners_phone.isBlank() && !owners_phone.isEmpty()) {
            parameters.put("owners_phone", "%"+owners_phone+"%");
        }
        if(!reason.isBlank() && !reason.isEmpty() && reasonIdx > 0) {
            parameters.put("reason", reason);
        }
        if(!make.isBlank() && !make.isEmpty() && makeIdx > 0) {
            parameters.put("make", make);
        }
        if(!model.isBlank() && !model.isEmpty() && modelIdx > 0) {
            parameters.put("model", model);
        }
        if(!color.isBlank() && !color.isEmpty() && colorIdx > 0) {
            parameters.put("color", color);
        }
        if(!year.isBlank() && !year.isEmpty() && yearIdx > 0) {
            parameters.put("veh_year", year);
        }
        this.vehicles = _controller.allVehicleOfInterest(parameters);
         jTableVehicles.setModel(new javax.swing.table.DefaultTableModel(
            this.vehicles,
            vehiclesOfInterestColumns
        ));
        EnableEditDelete(-1, jBtnEditVehicle, jBtnDeleteVehicle);
    }//GEN-LAST:event_jBtnSearchVehiclesActionPerformed

    private void jBtnSearchReasonsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnSearchReasonsActionPerformed
        String searchParameter = jTextReasonSearch.getText();
        jTableReasons.setModel(new javax.swing.table.DefaultTableModel(
            _controller.allReasonForInterest(searchParameter),
            new String[] { "Reason", "Description" }
        ));
        EnableEditDelete(-1, jBtnEditReason, jBtnDeleteReason);
    }//GEN-LAST:event_jBtnSearchReasonsActionPerformed

    private void jBtnSearchMakesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnSearchMakesActionPerformed
        String searchParameter = jTextMakeSearch.getText();
        jTableMakes.setModel(new javax.swing.table.DefaultTableModel(
        Stream.of(_controller.allVehicleMake(searchParameter)).map(s -> new String[]{s}).toArray(String[][]::new),
        new String[] { "Make" }
        ));
        EnableEditDelete(-1, jBtnEditMake, jBtnDeleteMake);
    }//GEN-LAST:event_jBtnSearchMakesActionPerformed

    private void jBtnSearchModelsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnSearchModelsActionPerformed
        String searchParameter = jTextModelSearch.getText();
        jTableModels.setModel(new javax.swing.table.DefaultTableModel(
                _controller.allModels(searchParameter),
                new String [] { "Model", "Make" }
        ));
        EnableEditDelete(-1, jBtnEditModel, jBtnDeleteModel);
    }//GEN-LAST:event_jBtnSearchModelsActionPerformed

    private void jTextLicensePlate_VehicleFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextLicensePlate_VehicleFocusLost
        EnableDisableSaveVehicle();
    }//GEN-LAST:event_jTextLicensePlate_VehicleFocusLost

    private void jComboReasonList_VehicleFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jComboReasonList_VehicleFocusLost
        EnableDisableSaveVehicle();
    }//GEN-LAST:event_jComboReasonList_VehicleFocusLost

    private void jComboMake_VehicleFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jComboMake_VehicleFocusLost
        EnableDisableSaveVehicle();
    }//GEN-LAST:event_jComboMake_VehicleFocusLost

    private void jComboModel_VehicleFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jComboModel_VehicleFocusLost
        EnableDisableSaveVehicle();
    }//GEN-LAST:event_jComboModel_VehicleFocusLost

    private void jBtnBackVehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnBackVehicleActionPerformed
        jPanelAddEditVehicle.setVisible(false);
        jPanelModelsList.setVisible(false);
        jPanelMakesList.setVisible(false);
        jPanelReasonsList.setVisible(false);
        jPanelFindVehicles.setVisible(true);
        jScrollPane1.setVisible(true);
        RefreshSearchControls();
    }//GEN-LAST:event_jBtnBackVehicleActionPerformed

    private void jButtonQuickAddModelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuickAddModelActionPerformed
        OpenAddEditModelModal(true);
    }//GEN-LAST:event_jButtonQuickAddModelActionPerformed

    private void jButtonQuickAddReasonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuickAddReasonActionPerformed
        OpenAddEditReasonModal(true);
    }//GEN-LAST:event_jButtonQuickAddReasonActionPerformed

    private void jButtonQuickAddMakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonQuickAddMakeActionPerformed
        OpenAddEditMakeModal(true);
    }//GEN-LAST:event_jButtonQuickAddMakeActionPerformed

    private void jComboModel_VehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboModel_VehicleActionPerformed
        EnableDisableSaveVehicle();
    }//GEN-LAST:event_jComboModel_VehicleActionPerformed

    private void jTextLicensePlate_VehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextLicensePlate_VehicleActionPerformed
        EnableDisableSaveVehicle();
    }//GEN-LAST:event_jTextLicensePlate_VehicleActionPerformed

    private void jBtnSaveVehicleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnSaveVehicleActionPerformed
        String licensePlate =  jTextLicensePlate_Vehicle.getText();
        String model = jComboModel_Vehicle.getSelectedItem().toString();
        String reason = jComboReasonList_Vehicle.getSelectedItem().toString();
        String make = jComboMake_Vehicle.getSelectedItem().toString();
        String ownersName = jTextOwner_Vehicle.getText();
        String ownersPhone = jTextPhoneNumber_Vehicle.getText();
        String color = jTextColor_Vehicle.getText();
        String veh_year = jTextYear_Vehicle.getText();
        
        boolean success;
        if(jLabelAddEditVehicleHeader.getText().contains("Edit")){
            //update
            success = _controller.updateVehicleOfInterest(licensePlate, reason, make, model, veh_year, color, ownersName, ownersPhone);
        }
        else{
            //save new
            success = _controller.createVehicleOfInterest(licensePlate, reason, make, model, veh_year, color, ownersName, ownersPhone);
        }
        
        if(success) {
            jLabelSaveMessage.setText("Vehicle saved.");
            jLabelAddEditVehicleHeader.setText("Edit Vehicle");
            jTextLicensePlate_Vehicle.setEnabled(false);
        }
        else {
            jLabelSaveMessage.setText("An error has occured.");
        }
        jLabelSaveMessage.setVisible(true);
    }//GEN-LAST:event_jBtnSaveVehicleActionPerformed
                                                                          
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainWindow.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainWindow.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainWindow.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainWindow.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
         
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                MainWindow mainWindow = new MainWindow();
                mainWindow.setVisible(true);
                //center on screen
                Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
                int frameWidth = mainWindow.getWidth();
                int frameHeight = mainWindow.getHeight();
                int x = (screenSize.width - frameWidth)/2;
                int y = (screenSize.height - frameHeight)/2;

                mainWindow.setLocation(x, y);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBtnAddMake;
    private javax.swing.JButton jBtnAddModel;
    private javax.swing.JButton jBtnAddReason;
    private javax.swing.JButton jBtnAddVehicle;
    private javax.swing.JButton jBtnAddVehicleSidebar;
    private javax.swing.JButton jBtnBackVehicle;
    private javax.swing.JButton jBtnClearFilters;
    private javax.swing.JButton jBtnClearMakesFilter;
    private javax.swing.JButton jBtnClearModelsFilter;
    private javax.swing.JButton jBtnClearReasonsFilter;
    private javax.swing.JButton jBtnDeleteMake;
    private javax.swing.JButton jBtnDeleteModel;
    private javax.swing.JButton jBtnDeleteReason;
    private javax.swing.JButton jBtnDeleteVehicle;
    private javax.swing.JButton jBtnEditMake;
    private javax.swing.JButton jBtnEditModel;
    private javax.swing.JButton jBtnEditReason;
    private javax.swing.JButton jBtnEditVehicle;
    private javax.swing.JButton jBtnMakesSidebar;
    private javax.swing.JButton jBtnModelsSidebar;
    private javax.swing.JButton jBtnReasonsSidebar;
    private javax.swing.JButton jBtnSaveAddNewVehicle;
    private javax.swing.JButton jBtnSaveVehicle;
    private javax.swing.JButton jBtnSearchMakes;
    private javax.swing.JButton jBtnSearchModels;
    private javax.swing.JButton jBtnSearchReasons;
    private javax.swing.JButton jBtnSearchVehicles;
    private javax.swing.JButton jBtnSearchVehiclesSidebar;
    private javax.swing.JButton jButtonQuickAddMake;
    private javax.swing.JButton jButtonQuickAddModel;
    private javax.swing.JButton jButtonQuickAddReason;
    private javax.swing.JComboBox<String> jComboColorListSearch;
    private javax.swing.JComboBox<String> jComboMakeSearch;
    private javax.swing.JComboBox<String> jComboMake_Vehicle;
    private javax.swing.JComboBox<String> jComboModelListSearch;
    private javax.swing.JComboBox<String> jComboModel_Vehicle;
    private javax.swing.JComboBox<String> jComboReasonListSearch;
    private javax.swing.JComboBox<String> jComboReasonList_Vehicle;
    private javax.swing.JComboBox<String> jComboYearListSearch;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabelAddEditVehicleHeader;
    private javax.swing.JLabel jLabelColorListSearch;
    private javax.swing.JLabel jLabelColor_Vehicle;
    private javax.swing.JLabel jLabelFindVehiclesHeader;
    private javax.swing.JLabel jLabelLicensePlate_Vehicle;
    private javax.swing.JLabel jLabelMakeListSearch;
    private javax.swing.JLabel jLabelMake_Vehicle;
    private javax.swing.JLabel jLabelMakesHeader;
    private javax.swing.JLabel jLabelModelListSearch;
    private javax.swing.JLabel jLabelModel_Vehicle;
    private javax.swing.JLabel jLabelModelsHeader;
    private javax.swing.JLabel jLabelOwnerInformation;
    private javax.swing.JLabel jLabelOwnerLPNSearch;
    private javax.swing.JLabel jLabelOwner_Vehicle;
    private javax.swing.JLabel jLabelPhoneNumber_Vehicle;
    private javax.swing.JLabel jLabelPhoneSearch;
    private javax.swing.JLabel jLabelReasonListSearch;
    private javax.swing.JLabel jLabelReason_Vehicle;
    private javax.swing.JLabel jLabelReasonsHeader;
    private javax.swing.JLabel jLabelSaveMessage;
    private javax.swing.JLabel jLabelVehicleInformation;
    private javax.swing.JLabel jLabelYearListSearch;
    private javax.swing.JLabel jLabelYearListSearch1;
    private javax.swing.JPanel jPanelAddEditVehicle;
    private javax.swing.JPanel jPanelFindVehicles;
    private javax.swing.JPanel jPanelMain;
    private javax.swing.JPanel jPanelMakesList;
    private javax.swing.JPanel jPanelModelsList;
    private javax.swing.JPanel jPanelReasonsList;
    private javax.swing.JPanel jPanelSidebar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPaneMakesSearch;
    private javax.swing.JScrollPane jScrollPaneModelsSearch;
    private javax.swing.JScrollPane jScrollPaneReasonsSearch;
    private javax.swing.JScrollPane jScrollPaneVehicleSearch;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTableMakes;
    private javax.swing.JTable jTableModels;
    private javax.swing.JTable jTableReasons;
    private javax.swing.JTable jTableVehicles;
    private javax.swing.JTextField jTextColor_Vehicle;
    private javax.swing.JTextField jTextLicensePlate_Vehicle;
    private javax.swing.JTextField jTextMakeSearch;
    private javax.swing.JTextField jTextModelSearch;
    private javax.swing.JTextField jTextOwnerLPNSearch;
    private javax.swing.JTextField jTextOwner_Vehicle;
    private javax.swing.JTextField jTextPhoneNumber_Vehicle;
    private javax.swing.JTextField jTextPhoneSearch;
    private javax.swing.JTextField jTextReasonSearch;
    private javax.swing.JTextField jTextYear_Vehicle;
    // End of variables declaration//GEN-END:variables
}
