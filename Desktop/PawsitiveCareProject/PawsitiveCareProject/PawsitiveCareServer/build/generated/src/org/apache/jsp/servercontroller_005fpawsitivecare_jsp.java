package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;
import java.util.Vector;
import java.util.Iterator;
import Connection.dbconnection;

public final class servercontroller_005fpawsitivecare_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");

  dbconnection db = new dbconnection();
   String key = request.getParameter("requestType").trim();
   System.out.print(key);
   

/////////////////  Login  //////////////////////

if (key.equals("login")) {
        String ln = request.getParameter("email");
        String lp = request.getParameter("pass");
        String st = "SELECT * from login where email='" + ln + "' and password='" + lp + "' AND status='1'";
        System.out.println(st);
        
        Iterator it = db.getData(st).iterator();
        if (it.hasNext()) {
            Vector v = (Vector) it.next();
            String ress = v.get(1) + "#" + v.get(4)+"#";
            out.print(ress);
            System.out.println("ss"+ress);
        } else {
            out.print("failed");
             System.out.println("No"+st);
        }
    }


/////////////////////////// USER SECTION /////////////////////////////////

/////  User Registration /////

 if (key.equals("UserReg")) {
    String un = request.getParameter("name");
    String e = request.getParameter("email");
    String ph = request.getParameter("phone");
    String pa = request.getParameter("password");
    String bc = request.getParameter("address");
    String i = request.getParameter("image");
    String ex = request.getParameter("latitudee");
    String ab = request.getParameter("longitudee");

    String insertQry = "SELECT COUNT(*) FROM `userregister` WHERE `email`='" + e + "' OR `phone`='" + ph + "'";
    System.out.println(insertQry);

    Iterator it = db.getData(insertQry).iterator();
    System.out.println("heloooooooooooooooooo");

    if (it.hasNext()) {
        Vector vec = (Vector) it.next();
        int max_vid = Integer.parseInt(vec.get(0).toString());
        System.out.println(max_vid);

        if (max_vid == 0) {
            String sq = "INSERT INTO userregister(name, email, phone, password, address, image, lati, longi) " +
                        "VALUES('" + un + "','" + e + "','" + ph + "','" + pa + "','" + bc + "','" + i + "','" + ex + "','" + ab + "')";
            String sq1 = "INSERT INTO login(uid, email, password, usertype, status) " +
                         "VALUES((SELECT MAX(uid) FROM userregister),'" + e + "','" + pa + "','User','1')";
            System.out.println(sq + "\n" + sq1);

            if (db.putData(sq) > 0 && db.putData(sq1) > 0) {
                // Fetch the newly inserted UID for pet details
                String getUidQuery = "SELECT MAX(uid) FROM userregister";
                Iterator uidIterator = db.getData(getUidQuery).iterator();
                String uid = "";
                if (uidIterator.hasNext()) {
                    Vector uidVec = (Vector) uidIterator.next();
                    uid = uidVec.get(0).toString();
                }

                // Insert pet details
                String sql = "INSERT INTO petdetails(uid, pname, pspec, pbreed, page, pgender, pdob, pweight, pheight, pimage) " +
                             "VALUES('" + uid + "','notadded','notadded','notadded','notadded','notadded','notadded','notadded','notadded','notadded')";
                System.out.println(sql);

                if (db.putData(sql) > 0) {
                    System.out.println("Registered with Pet Details");
                    out.println("Registered with Pet Details");
                } else {
                    System.out.println("Registration failed for Pet Details");
                    out.println("Registration failed for Pet Details");
                }
            } else {
                System.out.println("Registration failed");
                out.println("failed");
            }

        } else {
            System.out.println("Already Exist");
            out.println("Already Exist");
        }
    } else {
        out.println("failed");
    }
}

 
 //// USER ADD PETS /////

if (key.equals("Add_Pets")) {
    String uid = request.getParameter("uid");
    String na = request.getParameter("petname");
    String sp = request.getParameter("spec");
    String br = request.getParameter("breed");
    String ag = request.getParameter("age");
    String ge = request.getParameter("gender");
    String dob = request.getParameter("dob");
    String we = request.getParameter("weight");
    String he = request.getParameter("height");
    String im = request.getParameter("image");

    // ✅ Check if user exists in `userreg` (Assuming the user must exist)
    String checkUserQuery = "SELECT COUNT(*) FROM userregister WHERE uid='" + uid + "'";
    int userExists = Integer.parseInt(db.getSingleData(checkUserQuery));

    if (userExists > 0) {
        // ✅ Check if the user has pets
        String checkPetQuery = "SELECT COUNT(*) FROM petdetails WHERE uid='" + uid + "'";
        int petCount = Integer.parseInt(db.getSingleData(checkPetQuery));

        if (petCount == 0) {
            // ✅ User has no pets → Insert first pet
            String insertPetSql = "INSERT INTO petdetails (uid, pname, pspec, pbreed, page, pgender, pdob, pweight, pheight, pimage) " +
                                  "VALUES ('" + uid + "', '" + na + "', '" + sp + "', '" + br + "', '" + ag + "', '" + ge + "', '" + dob + "', '" + we + "', '" + he + "', '" + im + "')";
            int resInsertPet = db.putData(insertPetSql);

            if (resInsertPet > 0) {
                // ✅ Retrieve the newly inserted pet ID
                String getPetIdQuery = "SELECT pid FROM petdetails WHERE uid='" + uid + "' ORDER BY pid DESC LIMIT 1";
                String petId = db.getSingleData(getPetIdQuery);

                if (petId != null) {
                    // ✅ Insert health record for first pet
                    String insertHealthSql = "INSERT INTO health_records (uid, petid, Breed, Age, last_check-up_date, medical_conditions, medical_report_pet) " +
                                             "VALUES ('" + uid + "', '" + petId + "', '" + br + "', '" + ag + "', 'notadded', 'notadded', 'notadded')";
                    int resInsertHealth = db.putData(insertHealthSql);

                    if (resInsertHealth > 0) {
                        out.print("First pet added successfully");
                    } else {
                        out.print("Failed to insert health records");
                    }
                } else {
                    out.print("Failed to fetch pet ID");
                }
            } else {
                out.print("Failed to add first pet");
            }
        } else {
            // ✅ User already has a pet → Insert a new pet (instead of updating)
            String insertNewPetSql = "INSERT INTO petdetails (uid, pname, pspec, pbreed, page, pgender, pdob, pweight, pheight, pimage) " +
                                     "VALUES ('" + uid + "', '" + na + "', '" + sp + "', '" + br + "', '" + ag + "', '" + ge + "', '" + dob + "', '" + we + "', '" + he + "', '" + im + "')";
            int resInsertNewPet = db.putData(insertNewPetSql);

            if (resInsertNewPet > 0) {
                // ✅ Retrieve newly inserted pet ID
                String getNewPetIdQuery = "SELECT pid FROM petdetails WHERE uid='" + uid + "' ORDER BY pid DESC LIMIT 1";
                String newPetId = db.getSingleData(getNewPetIdQuery);

                if (newPetId != null) {
                    // ✅ Insert health record for new pet
                    String insertNewHealthSql = "INSERT INTO health_records (uid, petid, Breed, Age, last_check-up_date, medical_conditions, medical_report_pet) " +
                                                "VALUES ('" + uid + "', '" + newPetId + "', '" + br + "', '" + ag + "', 'notadded', 'notadded', 'notadded')";
                    int resInsertNewHealth = db.putData(insertNewHealthSql);

                    if (resInsertNewHealth > 0) {
                        out.print("New pet added successfully");
                    } else {
                        out.print("Failed to insert health records for new pet");
                    }
                } else {
                    out.print("Failed to fetch new pet ID");
                }
            } else {
                out.print("Failed to add new pet");
            }
        }
    } else {
        out.print("User does not exist");
    }
}





    
    //    VIEW PETS /////

if (key.equals("UserViewPet")) {
    String uid = request.getParameter("uid");
        String str3 = "SELECT `petdetails`.*,`userregister`.* FROM `petdetails`,`userregister` WHERE `userregister`.`uid`=`petdetails`.`uid` AND `userregister`.`uid`='" + uid + "'";
        System.out.println(str3);
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("pid", v.get(0).toString());
                jsonobj.put("puid", v.get(1).toString());
                jsonobj.put("pename", v.get(2).toString());
                jsonobj.put("pespec", v.get(3).toString());
                jsonobj.put("pebreed", v.get(4).toString());
                jsonobj.put("peage", v.get(5).toString());
                jsonobj.put("pgen", v.get(6).toString());
                jsonobj.put("pdob", v.get(7).toString());
                jsonobj.put("pwei", v.get(8).toString());
                jsonobj.put("phei", v.get(9).toString());
                jsonobj.put("pimg", v.get(10).toString());
//                jsonobj.put("sugid", v.get(11).toString());
//                jsonobj.put("supetid", v.get(12).toString());
//                jsonobj.put("suuid", v.get(13).toString());
//                jsonobj.put("sudid", v.get(14).toString());
//                jsonobj.put("planame", v.get(15).toString());
//                jsonobj.put("meal", v.get(16).toString());
//                jsonobj.put("food", v.get(17).toString());
//                jsonobj.put("ingred", v.get(18).toString());
//                jsonobj.put("nutri", v.get(19).toString());
//                jsonobj.put("instruc", v.get(20).toString());
//                jsonobj.put("duration", v.get(21).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }



/////////////////////////////////////////////////////////////////

if (key.equals("getImage")) {
    String petid = request.getParameter("petid");
        String str3 = "SELECT * FROM `petdetails` WHERE `pid`='"+petid+"'";
        System.out.println(str3);
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("pid", v.get(0).toString());
                jsonobj.put("puid", v.get(1).toString());
                jsonobj.put("pename", v.get(2).toString());
                jsonobj.put("pespec", v.get(3).toString());
                jsonobj.put("pebreed", v.get(4).toString());
                jsonobj.put("peage", v.get(5).toString());
                jsonobj.put("pgen", v.get(6).toString());
                jsonobj.put("pdob", v.get(7).toString());
                jsonobj.put("pwei", v.get(8).toString());
                jsonobj.put("phei", v.get(9).toString());
                jsonobj.put("pimg", v.get(10).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }



//Edit PETS//

if (key.equals("Edit_Pets")) {
        String pid = request.getParameter("pid");
        String uid = request.getParameter("uid");
        String na = request.getParameter("petname");
        String sp = request.getParameter("spec");
        String br = request.getParameter("breed");
        String ag = request.getParameter("age");
        String ge = request.getParameter("gender");
        String dob = request.getParameter("dob");
        String we = request.getParameter("weight");
        String he = request.getParameter("height");
        String im = request.getParameter("image");
        String sq5 = "UPDATE `petdetails` SET pname='"+na+"',pspec='"+sp+"',pbreed='"+br+"',page='"+ag+"',pgender='"+ge+"',pdob='"+dob+"',pweight='"+we+"',pheight='"+he+"',pimage='"+im+"' WHERE pid='"+pid+"' AND uid='"+uid+"'";
        System.out.println(sq5);
        int res2 = db.putData(sq5);
        if (res2 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }

////  USER VIEW DOCTOR /////

if (key.equals("UserViewDoctor")) {
        String str3 = "SELECT `login`.*,`doctorreg`.* FROM `doctorreg`,`login` WHERE `login`.`uid`=`doctorreg`.`did` AND `login`.`status`='1' AND `login`.`usertype`='Doctor'";
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("did", v.get(6).toString());
                jsonobj.put("dname", v.get(7).toString());
                jsonobj.put("demail", v.get(8).toString());
                jsonobj.put("dphone", v.get(9).toString());
                jsonobj.put("dpass", v.get(10).toString());
                jsonobj.put("ddob", v.get(11).toString());
                jsonobj.put("dage", v.get(12).toString());
                jsonobj.put("dyear", v.get(13).toString());
                jsonobj.put("dlicense", v.get(14).toString());
                jsonobj.put("daddress", v.get(15).toString());
                jsonobj.put("dimage", v.get(16).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }

//USER SEARCH DOCTOR

if (key.equals("UserSearchDoctor")) {
        System.out.println("heloo");
        String searchText = request.getParameter("searchValue").trim();
        String text = "%" + searchText + "%";
        String qry = "select * from `doctorreg` where daddress like '" + text + "'";
        System.out.println("qry=" + qry);
        JSONArray array = new JSONArray();
        Iterator itr = db.getData(qry).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("did", v.get(0).toString());
                jsonobj.put("dname", v.get(1).toString());
                jsonobj.put("demail", v.get(2).toString());
                jsonobj.put("dphone", v.get(3).toString());
                jsonobj.put("dpass", v.get(4).toString());
                jsonobj.put("ddob", v.get(5).toString());
                jsonobj.put("dage", v.get(6).toString());
                jsonobj.put("dyear", v.get(7).toString());
                jsonobj.put("dlicense", v.get(8).toString());
                jsonobj.put("daddress", v.get(9).toString());
                jsonobj.put("dimage", v.get(10).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);
            
            
        } else {
            out.println("failed");
        }
    }


//GETTING PET NAME

if (key.equals("getName")) {
    String uid = request.getParameter("u_id");
    String sqll = "SELECT `petdetails`.`uid`,`pid`,`pname`,`userregister`.`uid` FROM `userregister`,`petdetails` WHERE `userregister`.`uid`=`petdetails`.`uid` AND `userregister`.`uid`='"+uid+"'";
    System.out.println(sqll);

    Iterator it = db.getData(sqll).iterator();
    JSONArray jsonArray = new JSONArray();

    while (it.hasNext()) {
        Vector v = (Vector) it.next();
        String pid = v.get(1).toString();
        String pname = v.get(2).toString();

        // Create a JSON object to store u_id and name
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("pid", pid);
        jsonObject.put("pname", pname);

        // Add the JSON object to the array
        jsonArray.add(jsonObject);

        System.out.println("pid: " + pid + ", pname: " + pname);
    }

    if (!jsonArray.isEmpty()) {
        out.print(jsonArray.toJSONString());
    } else {
        out.print("failed");
        System.out.println("No records found: " + sqll);
    }
}


 //User Appointment Request
   
    if (key.equals("user_Request")) {
        String did = request.getParameter("d_id");
        String uid = request.getParameter("u_id");
        String p_id = request.getParameter("p_id");
        String di = request.getParameter("disename");
        String ty = request.getParameter("type");
        String sy = request.getParameter("symptoms");
        String se = request.getParameter("severity");
        String co = request.getParameter("contigous");
        String de = request.getParameter("descr");
        String da = request.getParameter("date");
        String pd = request.getParameter("pdf");
        String sql = "INSERT INTO `disease`(`uid`,`did`,`pid`,`disease_name`,`dpet_type`,`symptoms`,`severity`,`start_date`,`descr`,`contagious`,`pdf`,`d_status`)VALUES('" + uid + "','" + did + "','" + p_id + "','" + di + "','" + ty + "','" + sy + "','" + se + "','" + da + "','" + de + "','" + co + "','" + pd + "','Requested')";
        System.out.println(sql);
        int res2 = db.putData(sql);
        if (res2 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }
    
    
////  UserVIew Appointmet /////

if (key.equals("userViewAppoint")) {
    String uid = request.getParameter("uid");
        String str3 = "SELECT `doctorreg`.`dname`,`appointment`.* FROM `doctorreg`,`appointment` WHERE `doctorreg`.`did`=`appointment`.`did` AND `appointment`.`a_status` IN ('Scheduled', 'Paid') AND `appointment`.`uid`='"+ uid +"'";
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("dname", v.get(0).toString());
                jsonobj.put("aid", v.get(1).toString());
                jsonobj.put("auid", v.get(2).toString());
                jsonobj.put("adid", v.get(3).toString());
                jsonobj.put("adis_id", v.get(4).toString());
                jsonobj.put("afee", v.get(5).toString());
                jsonobj.put("adate", v.get(6).toString());
                jsonobj.put("atime", v.get(7).toString());
                jsonobj.put("astatus", v.get(8).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    } 

//User PayDoctor
    if (key.equals("userPayDoctor")) {
        String uid = request.getParameter("user_id");
        String did = request.getParameter("did");
        String dis = request.getParameter("disid");
        String aid = request.getParameter("aid");
        String sql = "UPDATE `appointment` SET `a_status`='Paid' WHERE `aid`='" + aid + "'";
        String sq2 = "UPDATE `disease` SET `d_status`='Paid' WHERE `disease_id`='" + dis + "'";
        int res2 = db.putData(sql);
        int res3 = db.putData(sq2);
        if (res2 > 0 && res3 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }
    
    
    
//// USER PROFILE
    if (key.equals("userProfile")) {
        String uid = request.getParameter("uid");
        String st = "SELECT * FROM `userregister` WHERE `uid`='" + uid + "'";
        Iterator it = db.getData(st).iterator();
        if (it.hasNext()) {
            Vector v = (Vector) it.next();
            String ress = v.get(0) + "#" + v.get(1) + "#" + v.get(2) + "#" + v.get(3) + "#" + v.get(4) + "#" + v.get(5) + "#" + v.get(6) + "#";
            out.print(ress);
            System.out.println("ss" + ress);
        } else {
            out.print("failed");
            System.out.println("No" + st);
        }
    }
    
 
    
// EDIT PROFILE
    if (key.equals("Edit_User")) {
        String id = request.getParameter("uid");
        String na = request.getParameter("name");
        String em = request.getParameter("email");
        String ph = request.getParameter("phn");
        String pa = request.getParameter("passwd");
        String ad = request.getParameter("address");
        String im = request.getParameter("image");
        String sq5 = "UPDATE `userregister` SET name='" + na + "',email='" + em + "',phone='" + ph + "',password='" + pa + "',address='" + ad + "',image='" + im + "' WHERE uid='" + id + "'";
        String st = "UPDATE `login` SET password='" + pa + "',email='" + em + "' WHERE uid='" + id + "' AND usertype='User'";
        System.out.println("EEE" + sq5);
        int res6 = db.putData(sq5);
        int res7 = db.putData(st);
        if (res6 > 0 && res7 > 0) {
            out.print("success");
        } else {
            out.print("failed");
        }

    }
    
    
////  UserVIew SUGGEST DIETPLANS /////

//if (key.equals("UserViewDiet")) {
//    String uid = request.getParameter("uid");
//        String str3 = "SELECT `suggestdiet`.*,`userregister`.`uid`,`name`,`petdetails`.`pname`,`dietplans`.`plan_name` FROM `userregister`,`suggestdiet`,`petdetails`,`dietplans` WHERE `userregister`.`uid`=`petdetails`.`uid` AND `suggestdiet`.`uid`=`userregister`.`uid` AND `petdetails`.`pid`=`suggestdiet`.`petid` AND `petdetails`.`pid`=`suggestdiet`.`petid` AND `dietplans`.`diet_id`=`suggestdiet`.`dietid` AND `suggestdiet`.`uid`='" + uid + "'";
//        Iterator itr = db.getData(str3).iterator();
//        JSONArray jsonarray = new JSONArray();
//        if (itr.hasNext()) {
//            while (itr.hasNext()) {
//                Vector v = (Vector) itr.next();
//                JSONObject jsonobj = new JSONObject();
//                jsonobj.put("sugid", v.get(0).toString());
//                jsonobj.put("supetid", v.get(1).toString());
//                jsonobj.put("suuid", v.get(2).toString());
//                jsonobj.put("sudid", v.get(3).toString());
//                jsonobj.put("sudesc", v.get(4).toString());
//                jsonobj.put("sudietid", v.get(5).toString());
//                jsonobj.put("uname", v.get(7).toString());
//                jsonobj.put("pename", v.get(8).toString());
//                jsonobj.put("planame", v.get(9).toString());
//                jsonarray.add(jsonobj);   
//            }
//            out.print(jsonarray);
//
//            System.out.print(jsonarray);
//
//        } else {
//            out.println("failed");
//        }
//    }




//GETTING PET NAME

if (key.equals("getPetName")) {
    String uid = request.getParameter("uid");
    String sqll = "SELECT `petdetails`.`uid`,`pid`,`pname`,`userregister`.`uid` FROM `userregister`,`petdetails` WHERE `userregister`.`uid`=`petdetails`.`uid` AND `userregister`.`uid`='"+uid+"'";
    System.out.println(sqll);

    Iterator it = db.getData(sqll).iterator();
    JSONArray jsonArray = new JSONArray();

    while (it.hasNext()) {
        Vector v = (Vector) it.next();
        String pid = v.get(1).toString();
        String pname = v.get(2).toString();

        // Create a JSON object to store u_id and name
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("pid", pid);
        jsonObject.put("pname", pname);

        // Add the JSON object to the array
        jsonArray.add(jsonObject);

        System.out.println("pid: " + pid + ", pname: " + pname);
    }

    if (!jsonArray.isEmpty()) {
        out.print(jsonArray.toJSONString());
    } else {
        out.print("failed");
        System.out.println("No records found: " + sqll);
    }
}



//ADD REMINDERS

if (key.equals("Add_reminders")) {
        String uid = request.getParameter("uid");
        String pid = request.getParameter("petid");
        String ty = request.getParameter("remtype");
        String da = request.getParameter("remdate");
        String ti = request.getParameter("remtime");
        String no = request.getParameter("remnotes");
        String sql="INSERT INTO `pet_reminders`(`uid`,`petid`,`reminder_type`,`reminder_date`,`reminder_time`,`rem_notes`)VALUES('"+uid+"','"+pid+"','"+ty+"','"+da+"','"+ti+"','"+no+"')";
        int res2 = db.putData(sql);
        if (res2 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }



// VIEW REMAINDERS
if (key.equals("UserViewRemainders")) {
    String uid = request.getParameter("uid");
        String str3 = "SELECT `userregister`.*,`petdetails`.*,`pet_reminders`.* FROM `pet_reminders`,`userregister`,`petdetails` WHERE `userregister`.`uid`=`petdetails`.`uid` AND `pet_reminders`.`uid`=`userregister`.`uid` AND `petdetails`.`pid`=`pet_reminders`.`petid` AND `userregister`.`uid`='"+uid+"'";
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("remid", v.get(20).toString());
                jsonobj.put("remuid", v.get(22).toString());
                jsonobj.put("rempetid", v.get(21).toString());
                jsonobj.put("remtype", v.get(23).toString());
                jsonobj.put("remdate", v.get(25).toString());
                jsonobj.put("remtime", v.get(24).toString());
                jsonobj.put("remnotes", v.get(26).toString());
                jsonobj.put("pename", v.get(11).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }



//GETTING PET NAME

if (key.equals("getNamePt")) {
    String uid = request.getParameter("uid");
    String sqll = "SELECT `petdetails`.`uid`,`pid`,`pname`,`userregister`.`uid` FROM `userregister`,`petdetails` WHERE `userregister`.`uid`=`petdetails`.`uid` AND `userregister`.`uid`='"+uid+"'";
    System.out.println(sqll);

    Iterator it = db.getData(sqll).iterator();
    JSONArray jsonArray = new JSONArray();

    while (it.hasNext()) {
        Vector v = (Vector) it.next();
        String pid = v.get(1).toString();
        String pname = v.get(2).toString();

        // Create a JSON object to store u_id and name
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("pid", pid);
        jsonObject.put("pname", pname);

        // Add the JSON object to the array
        jsonArray.add(jsonObject);

        System.out.println("pid: " + pid + ", pname: " + pname);
    }

    if (!jsonArray.isEmpty()) {
        out.print(jsonArray.toJSONString());
    } else {
        out.print("failed");
        System.out.println("No records found: " + sqll);
    }
}


 //User Add Health Records
   
    if (key.equals("AddHealth")) {
        String uid = request.getParameter("uid");
        String pid = request.getParameter("petid");
        String br = request.getParameter("breed");
        String ag = request.getParameter("age");
        String me = request.getParameter("medical");
        String re = request.getParameter("report");
        String da = request.getParameter("lastcheckup");
        String sql = "INSERT INTO `health_records`(`uid`,`petid`,`Breed`,`Age`,`last_check-up_date`,`medical_conditions`,`medical_report_pet`)VALUES('" + uid + "','" + pid + "','" + br + "','" + ag + "','" + da + "','" + me + "','" + re + "')";
        System.out.println(sql);
        int res2 = db.putData(sql);
        if (res2 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }
    
    
       //    VIEW Health Records /////

if (key.equals("UserViewRecords")) {
    String uid = request.getParameter("uid");
        String str3 = "SELECT `petdetails`.*,`userregister`.*,`health_records`.* FROM `petdetails`,`userregister`,`health_records` WHERE `userregister`.`uid`=`petdetails`.`uid` AND `health_records`.`uid`=`userregister`.`uid` AND `health_records`.`petid`=`petdetails`.`pid` AND `userregister`.`uid`='" + uid + "'";
        System.out.println(str3);
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("heaid", v.get(20).toString());
                jsonobj.put("heauid", v.get(21).toString());
                jsonobj.put("heapid", v.get(22).toString());
                jsonobj.put("hea_breed", v.get(23).toString());
                jsonobj.put("hea_age", v.get(24).toString());
                jsonobj.put("hea_date", v.get(25).toString());
                jsonobj.put("hea_medical", v.get(26).toString());
                jsonobj.put("hea_report", v.get(27).toString());
                jsonobj.put("pename", v.get(2).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }


//GETTING PET NAME

if (key.equals("getNameForPets")) {
    String uid = request.getParameter("u_id");
    String sqll = "SELECT `petdetails`.`uid`,`pid`,`pname`,`userregister`.`uid` FROM `userregister`,`petdetails` WHERE `userregister`.`uid`=`petdetails`.`uid` AND `userregister`.`uid`='"+uid+"'";
    System.out.println(sqll);

    Iterator it = db.getData(sqll).iterator();
    JSONArray jsonArray = new JSONArray();

    while (it.hasNext()) {
        Vector v = (Vector) it.next();
        String pid = v.get(1).toString();
        String pname = v.get(2).toString();

        // Create a JSON object to store u_id and name
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("pid", pid);
        jsonObject.put("pname", pname);

        // Add the JSON object to the array
        jsonArray.add(jsonObject);

        System.out.println("pid: " + pid + ", pname: " + pname);
    }

    if (!jsonArray.isEmpty()) {
        out.print(jsonArray.toJSONString());
    } else {
        out.print("failed");
        System.out.println("No records found: " + sqll);
    }
}



 //User Appointment Request
   
    if (key.equals("userRequestDiets")) {
        String did = request.getParameter("d_id");
        String uid = request.getParameter("u_id");
        String p_id = request.getParameter("p_id");
        String pl = request.getParameter("plan");
        String al = request.getParameter("allergy");
        String co = request.getParameter("concern");
        String no = request.getParameter("notes");
        String pr = request.getParameter("prefer");
        String sql = "INSERT INTO `dietplanrequests`(`uid`,`did`,`petid`,`current_dietplan`,`allergies`,`additional_notes`,`diet_preference`,`dietary_concerns`,`req_status`)VALUES('" + uid + "','" + did + "','" + p_id + "','" + pl + "','" + al + "','" + no + "','" + pr + "','" + co + "','Requested')";
        System.out.println(sql);
        int res2 = db.putData(sql);
        if (res2 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }
    
    
    
      //    VIEW DIET PLANS /////

if (key.equals("UserViewDiet")) {
    String uid = request.getParameter("uid");
        String str3 = "SELECT `petdetails`.*,`userregister`.*,`suggestdiet`.* FROM `petdetails`,`userregister`,`suggestdiet` WHERE `userregister`.`uid`=`petdetails`.`uid` AND `suggestdiet`.`uid`=`userregister`.`uid` AND `suggestdiet`.`petid`=`petdetails`.`pid` AND `userregister`.`uid`='" + uid + "'";
       System.out.println(str3);
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("diet_id", v.get(20).toString());
                jsonobj.put("diet_petid", v.get(21).toString());
                jsonobj.put("diet_uid", v.get(22).toString());
                jsonobj.put("planame", v.get(24).toString());
                jsonobj.put("meal", v.get(25).toString());
                jsonobj.put("food", v.get(26).toString());
                jsonobj.put("ingred", v.get(27).toString());
                jsonobj.put("nutri", v.get(28).toString());
                jsonobj.put("instruc", v.get(29).toString());
                jsonobj.put("duration", v.get(30).toString());
                jsonobj.put("pename", v.get(2).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }

    
 
// VIEW ADOPTIONS

if (key.equals("userViewAdoptions")) {
        String str3 = "SELECT * FROM `adoption`";
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("adopid", v.get(0).toString());
                jsonobj.put("adoptype", v.get(1).toString());
                jsonobj.put("adopgender", v.get(2).toString());
                jsonobj.put("adopbreed", v.get(3).toString());
                jsonobj.put("adopsize", v.get(4).toString());
                jsonobj.put("adophealth", v.get(5).toString());
                jsonobj.put("adopage", v.get(6).toString());
                jsonobj.put("adopfee", v.get(7).toString());
                jsonobj.put("adopimg", v.get(8).toString());
       
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }


//REQUEST ADOPTION

if (key.equals("userReqAdoption")) {
        String uid = request.getParameter("uid");
        String aid = request.getParameter("adoptid");
        String ty = request.getParameter("type");
        String br = request.getParameter("breed");
        String re = request.getParameter("reason");
        String to = request.getParameter("total");
        String cv = request.getParameter("cvv");
        String ca = request.getParameter("cardno");
        String ac = request.getParameter("acc_num");
        String an = request.getParameter("acc_nam");
        String ex = request.getParameter("exp_date");
        String sql="INSERT INTO `adoptionrequests`(`uid`,`adid`,`atype`,`abreed`,`areason`,`atotal`,`acc_nam`,`acc_num`,`cvv`,`card_no`,`exp_date`,`status`)VALUES('"+uid+"','"+aid+"','"+ty+"','"+br+"','"+re+"','"+to+"','"+an+"','"+ac+"','"+cv+"','"+ca+"','"+ex+"','Requested')";
        int res2 = db.putData(sql);
        if (res2 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }



 
/////////////////////////// DOCTOR SECTION /////////////////////////////////

/////  Doctor Registration /////

 if (key.equals("DoctorReg")) {
        String un=request.getParameter("name");
        String e = request.getParameter("email");
        String ph = request.getParameter("phone");
        String pa = request.getParameter("password");
        String l=request.getParameter("age");
        String h = request.getParameter("dob");
        String di = request.getParameter("year");
        String li = request.getParameter("lic");
         String bc = request.getParameter("address");
        String i = request.getParameter("image");
        String ex = request.getParameter("latitudee");
        String ab = request.getParameter("longitudee");
        String insertQry = "SELECT COUNT(*) FROM doctorreg WHERE `demail`='"+e+"' OR `dphone`='"+ph+"'";
        System.out.println(insertQry);
        Iterator it = db.getData(insertQry).iterator();
        System.out.println("heloooooooooooooooooo");
        if (it.hasNext()) {
            Vector vec = (Vector)it.next();
            int max_vid = Integer.parseInt(vec.get(0).toString());
            System.out.println(max_vid);
             if (max_vid == 0) {
                String sq = "INSERT into doctorreg(dname,demail,dphone,dpassword,dage,ddob,dyear,dlic,dimage,daddress,lati,longi)values('"+un+"','"+e+"','" + ph + "','" + pa + "','" + l + "','" + h + "','" + di + "','"+ li +"','"+i +"','"+ bc+"','"+ ex +"','"+ ab +"')";
                 String sq1 = "INSERT into login(uid,email,password,usertype,status)values((select max(did) from doctorreg),'" + e + "','" + pa + "','Doctor','0')";
                System.out.println(sq + "\n" + sq1);

                if (db.putData(sq) > 0 && db.putData(sq1) > 0) {

                      System.out.println("Registerd");
                    out.println("Registerd");

                } else {
                     System.out.println("Registration failed");
                    out.println("failed");
                }

            } else {
                System.out.println("Already Exist");
                out.println("Already Exist");
            }
        } else {
            out.println("failed");
        }

    }
 
 
 ////  DOCTOR VIEW USER REQUEST /////

if (key.equals("DoctorViewRequest")) {
    String uid = request.getParameter("d_id");
        String str3 = "SELECT `userregister`.*,`disease`.*,`petdetails`.* FROM `userregister`,`disease`,`petdetails` WHERE `userregister`.`uid`=`disease`.`uid` AND `petdetails`.`uid`=`userregister`.`uid` AND `petdetails`.`pid`=`disease`.`pid` AND `disease`.`did`='"+ uid +"' AND `disease`.`d_status`='Requested'";
        System.out.println(str3);
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("uid", v.get(0).toString());
                jsonobj.put("uname", v.get(1).toString());
                jsonobj.put("dis_id", v.get(9).toString());
                jsonobj.put("dis_uid", v.get(10).toString());
                jsonobj.put("dis_did", v.get(11).toString());
                jsonobj.put("dis_name", v.get(12).toString());
                jsonobj.put("dis_pet", v.get(13).toString());
                jsonobj.put("dis_sym", v.get(14).toString());
                jsonobj.put("dis_sev", v.get(15).toString());
                jsonobj.put("dis_date", v.get(16).toString());
                jsonobj.put("dis_desc", v.get(17).toString());
                jsonobj.put("dis_status", v.get(18).toString());
                jsonobj.put("dis_cont", v.get(19).toString());
                jsonobj.put("dis_pdf", v.get(20).toString());
                jsonobj.put("dis_pid", v.get(21).toString());
                jsonobj.put("pid", v.get(22).toString());
                jsonobj.put("pename", v.get(24).toString());
                jsonobj.put("pespec", v.get(25).toString());
                jsonobj.put("pebreed", v.get(26).toString());
                jsonobj.put("peage", v.get(27).toString());
                jsonobj.put("pgen", v.get(28).toString());
                jsonobj.put("pdob", v.get(29).toString());
                jsonobj.put("pwei", v.get(30).toString());
                jsonobj.put("phei", v.get(31).toString());
                jsonobj.put("pimg", v.get(32).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }


 //DOCTOR ADD AN APPOINTMENT
    if (key.equals("add_Appoint")) {
        String did = request.getParameter("did");
        String uid = request.getParameter("u_id");
        String dis_id = request.getParameter("dis_id");
        String pet_id = request.getParameter("petid");
        String fe = request.getParameter("fee");
        String da = request.getParameter("date");
        String ti = request.getParameter("time");
        String sql = "INSERT INTO `appointment`(`uid`,`dis_id`,`did`,`pid`,`fee`,`a_date`,`a_time`,`a_status`)VALUES('" + uid + "','" + dis_id + "','" + did + "','" + pet_id + "','" + fe + "','" + da + "','" + ti + "','Scheduled')";
        String sq2 = "UPDATE `disease` SET `d_status`='Approved' WHERE `disease_id`='" + dis_id + "'";
        int res2 = db.putData(sql);
        int res3 = db.putData(sq2);
        if (res2 > 0 && res3 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }
    
    
    ////  Doctor View Appointmet /////

    if (key.equals("DoctorViewAppoint")) {
        String did = request.getParameter("d_id");
        String str3 = "SELECT `userregister`.`name` ,`petdetails`.`pname`,`appointment`.* FROM `userregister`,`petdetails`,`appointment` WHERE `userregister`.`uid`=`appointment`.`uid` AND `userregister`.`uid`=`petdetails`.`uid` AND `appointment`.`did`='"+ did +"'";
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("uname", v.get(0).toString());
                jsonobj.put("pename", v.get(1).toString());
                jsonobj.put("aid", v.get(2).toString());
                jsonobj.put("auid", v.get(3).toString());
                jsonobj.put("adid", v.get(4).toString());
                jsonobj.put("adis_id", v.get(5).toString());
                jsonobj.put("afee", v.get(6).toString());
                jsonobj.put("adate", v.get(7).toString());
                jsonobj.put("atime", v.get(8).toString());
                jsonobj.put("astatus", v.get(9).toString());
                jsonobj.put("apetid", v.get(10).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }
    
    
    
//// DOCTOR PROFILE
    if (key.equals("doctorProfile")) {
        String id = request.getParameter("did");
        String st = "SELECT * FROM `doctorreg` WHERE `did`='" + id + "'";
        Iterator it = db.getData(st).iterator();
        if (it.hasNext()) {
            Vector v = (Vector) it.next();
            String ress = v.get(0) + "#" + v.get(1) + "#" + v.get(2) + "#" + v.get(3) + "#" + v.get(4) + "#" + v.get(5) + "#" + v.get(6) + "#" + v.get(7) + "#" + v.get(8) + "#" + v.get(9) + "#" + v.get(10) + "#";
            out.print(ress);
            System.out.println("ss" + ress);
        } else {
            out.print("failed");
            System.out.println("No" + st);
        }
    }
    
// EDIT PROFILE
    if (key.equals("Edit_Doctor")) {
        String id = request.getParameter("did");
        String na = request.getParameter("name");
        String em = request.getParameter("email");
        String ph = request.getParameter("phn");
        String pa = request.getParameter("passwd");
        String ag = request.getParameter("age");
        String ex = request.getParameter("exp");
        String dob = request.getParameter("dob");
        String li = request.getParameter("li");
        String ad = request.getParameter("address");
        String im = request.getParameter("image");
        String sq5 = "UPDATE `doctorreg` SET dname='" + na + "',demail='" + em + "',dphone='" + ph + "',dpassword='" + pa + "',daddress='" + ad + "',dyear='" + ex + "',dage='" + ag + "',ddob='" + dob + "',dlic='" + li + "',dimage='" + im + "' WHERE did='" + id + "'";
        String st = "UPDATE `login` SET password='" + pa + "',email='" + em + "' WHERE uid='" + id + "' AND usertype='Doctor'";
        System.out.println("EEE" + sq5);
        int res6 = db.putData(sq5);
        int res7 = db.putData(st);
        if (res6 > 0 && res7 > 0) {
            out.print("success");
        } else {
            out.print("failed");
        }

    }
    
    
  //    VIEW PETS /////

if (key.equals("DoctorViewPets")) {
    String uid = request.getParameter("uid");
        String str3 = "SELECT * FROM `petdetails` WHERE `petdetails`.`pname`!='notadded'";
        System.out.println(str3);
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("pid", v.get(0).toString());
                jsonobj.put("puid", v.get(1).toString());
                jsonobj.put("pename", v.get(2).toString());
                jsonobj.put("pespec", v.get(3).toString());
                jsonobj.put("pebreed", v.get(4).toString());
                jsonobj.put("peage", v.get(5).toString());
                jsonobj.put("pgen", v.get(6).toString());
                jsonobj.put("pdob", v.get(7).toString());
                jsonobj.put("pwei", v.get(8).toString());
                jsonobj.put("phei", v.get(9).toString());
                jsonobj.put("pimg", v.get(10).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }



////  DOCTOR VIEW USER DIET PLAN REQUEST /////

if (key.equals("DoctorViewDietRequest")) {
    String uid = request.getParameter("d_id");
        String str3 = "SELECT `userregister`.*,`dietplanrequests`.*,`petdetails`.* FROM `userregister`,`dietplanrequests`,`petdetails` WHERE `userregister`.`uid`=`dietplanrequests`.`uid` AND `petdetails`.`uid`=`userregister`.`uid` AND `petdetails`.`pid`=`dietplanrequests`.`petid` AND `dietplanrequests`.`did`='"+ uid +"' AND `dietplanrequests`.`req_status`='Requested'";
        System.out.println(str3);
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("uid", v.get(0).toString());
                jsonobj.put("uname", v.get(1).toString());
                jsonobj.put("reqid", v.get(9).toString());
                jsonobj.put("requid", v.get(11).toString());
                jsonobj.put("reqpid", v.get(10).toString());
                jsonobj.put("reqdid", v.get(12).toString());
                jsonobj.put("cudiet", v.get(14).toString());
                jsonobj.put("aller", v.get(15).toString());
                jsonobj.put("notes", v.get(16).toString());
                jsonobj.put("prefer", v.get(17).toString());
                jsonobj.put("concer", v.get(18).toString());
                jsonobj.put("reqsta", v.get(13).toString());
                jsonobj.put("pid", v.get(19).toString());
                jsonobj.put("pename", v.get(21).toString());
                jsonobj.put("pespec", v.get(22).toString());
                jsonobj.put("pebreed", v.get(23).toString());
                jsonobj.put("peage", v.get(24).toString());
                jsonobj.put("pgen", v.get(25).toString());
                jsonobj.put("pdob", v.get(26).toString());
                jsonobj.put("pwei", v.get(27).toString());
                jsonobj.put("phei", v.get(28).toString());
                jsonobj.put("pimg", v.get(29).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }



//SUGGEST AN DIET
if (key.equals("userSuggestDiet")) {
    String did = request.getParameter("d_id");       
    String uid = request.getParameter("uid");      
    String pet_id = request.getParameter("petid");  
    String na = request.getParameter("plana");      
    String me = request.getParameter("meal");       
    String fo = request.getParameter("food");       
    String ing = request.getParameter("ingred");    
    String ins = request.getParameter("instr");     
    String nu = request.getParameter("nutrit");     
    String du = request.getParameter("duratn");    

    String checkQuery = "SELECT COUNT(*) FROM `suggestdiet` WHERE `did`='" + did + "' AND `uid`='" + uid + "' AND `petid`='" + pet_id + "'";
    Iterator it = db.getData(checkQuery).iterator();
    int recordExists = 0;
    if (it.hasNext()) {
        Vector vec = (Vector) it.next();
        recordExists = Integer.parseInt(vec.get(0).toString());
    }
    if (recordExists > 0) {
        String updateSql = "UPDATE suggestdiet SET meal_schedule='" + me + "',plan_name='" + na + "',food_type='" + fo + "',ingredients='" + ing + "',nutritional_values='" + nu + "',special_instructions='" + ins + "',diet_duration='" + du + "' WHERE did='" + did + "' AND uid='" + uid + "' AND petid='" + pet_id + "'";
        int resUpdate = db.putData(updateSql);
        if (resUpdate > 0) {
            out.print("success");
        } else {
            out.print("update failed");
        }
    } else {
        String insertSql = "INSERT INTO `suggestdiet`(`did`, `uid`, `petid`, `meal_schedule`, `plan_name`, `food_type`, `ingredients`, `nutritional_values`, `special_instructions`, `diet_duration`) " +
                           "VALUES ('" + did + "', '" + uid + "', '" + pet_id + "', '" + me + "', '" + na + "', '" + fo + "', '" + ing + "', '" + nu + "', '" + ins + "', '" + du + "')";
        int resInsert = db.putData(insertSql);
        if (resInsert > 0) {
            out.print("success");
        } else {
            out.print("insert failed");
        }
    }
}

       
//GETTING DIET NAME

if (key.equals("getDiet")) {
    String sqll = "SELECT * FROM `dietplans`";
    System.out.println(sqll);

    Iterator it = db.getData(sqll).iterator();
    JSONArray jsonArray = new JSONArray();

    while (it.hasNext()) {
        Vector v = (Vector) it.next();
        String dietidd = v.get(0).toString();
        String dietname = v.get(1).toString();

        // Create a JSON object to store u_id and name
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("dietidd", dietidd);
        jsonObject.put("dietname", dietname);

        // Add the JSON object to the array
        jsonArray.add(jsonObject);

        System.out.println("dietidd " + dietidd + ", dietname " + dietname);
    }

    if (!jsonArray.isEmpty()) {
        out.print(jsonArray.toJSONString());
    } else {
        out.print("failed");
        System.out.println("No records found: " + sqll);
    }
}
    
/////////////////////////// ADMIN SECTION /////////////////////////////////

/////  Admin View Users /////

if (key.equals("AdminViewUser")) {
        String str3 = "SELECT `userregister`.*, `petdetails`.*, `login`.* FROM `userregister`, `petdetails`, `login` WHERE `userregister`.`uid` = `login`.`uid` AND `login`.`usertype` = 'user' AND `userregister`.`uid` = `petdetails`.`uid`";
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("uid", v.get(0).toString());
                jsonobj.put("uname", v.get(1).toString());
                jsonobj.put("uemail", v.get(2).toString());
                jsonobj.put("uphone", v.get(3).toString());
                jsonobj.put("upass", v.get(4).toString());
                jsonobj.put("uaddress", v.get(5).toString());
                jsonobj.put("uimage", v.get(6).toString());
                jsonobj.put("pid", v.get(9).toString());
                jsonobj.put("puid", v.get(10).toString());
                jsonobj.put("pename", v.get(11).toString());
                jsonobj.put("pespec", v.get(12).toString());
                jsonobj.put("pebreed", v.get(13).toString());
                jsonobj.put("peage", v.get(14).toString());
                jsonobj.put("pgen", v.get(15).toString());
                jsonobj.put("pdob", v.get(16).toString());
                jsonobj.put("pwei", v.get(17).toString());
                jsonobj.put("phei", v.get(18).toString());
                jsonobj.put("pimg", v.get(19).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }
 
/////  Admin View Doctors /////

if (key.equals("AdminViewDoctor")) {
        String str3 = "SELECT * FROM `doctorreg` ORDER BY `did` DESC";
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("did", v.get(0).toString());
                jsonobj.put("dname", v.get(1).toString());
                jsonobj.put("demail", v.get(2).toString());
                jsonobj.put("dphone", v.get(3).toString());
                jsonobj.put("dpass", v.get(4).toString());
                jsonobj.put("ddob", v.get(5).toString());
                jsonobj.put("dage", v.get(6).toString());
                jsonobj.put("dyear", v.get(7).toString());
                jsonobj.put("dlicense", v.get(8).toString());
                jsonobj.put("daddress", v.get(9).toString());
                jsonobj.put("dimage", v.get(10).toString());
                jsonobj.put("dlati", v.get(11).toString());
                jsonobj.put("dlongi", v.get(12).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }

////// Admin Accept Doctor //////

if (key.equals("acceptdoctor")) {
        String  id=request.getParameter("did");
        String sqll = "UPDATE login SET status='1' WHERE uid='"+id+"'";
                System.out.println(sqll);

        int resu = db.putData(sqll);
        if (resu > 0) {
            out.print("success");
        } else {
            out.print("failed");
        }
        
    }

//// ADMIN ADD DIET PLANS /////
   
    if (key.equals("Add_Dietplans")) {
        String na = request.getParameter("plana");
        String ty = request.getParameter("petty");
        String ag = request.getParameter("age");
        String me = request.getParameter("meal");
        String fo = request.getParameter("food");
        String ing = request.getParameter("ingred");
        String ins = request.getParameter("instr");
        String nu = request.getParameter("nutrit");
        String we = request.getParameter("weight");
        String du = request.getParameter("duratn");
        String sql = "INSERT INTO `dietplans`(`plan_name`,`pet_type`,`age_group`,`weight_range`,`meal_schedule`,`food_type`,`ingredients`,`nutritional_values`,`special_instructions`,`diet_duration`)VALUES('" + na + "','" + ty + "','" + ag + "','" + we + "','" + me + "','" + fo + "','" + ing + "','" + nu + "','" + ins + "','" + du + "')";
        int res2 = db.putData(sql);
        if (res2 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }
    
/////  Admin VIEW DIET PLANS /////

if (key.equals("AdminViewDiet")) {
        String str3 = "SELECT * FROM `dietplans` ORDER BY `diet_id` DESC";
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("planame", v.get(1).toString());
                jsonobj.put("petype", v.get(2).toString());
                jsonobj.put("age", v.get(3).toString());
                jsonobj.put("weight", v.get(4).toString());
                jsonobj.put("meal", v.get(5).toString());
                jsonobj.put("food", v.get(6).toString());
                jsonobj.put("ingred", v.get(7).toString());
                jsonobj.put("nutri", v.get(8).toString());
                jsonobj.put("instruc", v.get(9).toString());
                jsonobj.put("duration", v.get(10).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }

////  Admin View Appointmet /////

if (key.equals("AdminViewAppoint")) {
        String str3 = "SELECT `appointment`.*,`userregister`.`name`,`doctorreg`.`dname`,`petdetails`.`pname` FROM `appointment`,`userregister`,`doctorreg`,`petdetails` WHERE `appointment`.`did`=`doctorreg`.`did` AND `appointment`.`uid`=`userregister`.`uid` AND `userregister`.`uid`=`petdetails`.`uid` AND `appointment`.`pid`=`petdetails`.`pid`";
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("aid", v.get(0).toString());
                jsonobj.put("auid", v.get(1).toString());
                jsonobj.put("adid", v.get(2).toString());
                jsonobj.put("adis_id", v.get(3).toString());
                jsonobj.put("afee", v.get(4).toString());
                jsonobj.put("adate", v.get(5).toString());
                jsonobj.put("atime", v.get(6).toString());
                jsonobj.put("astatus", v.get(7).toString());
                jsonobj.put("apetid", v.get(8).toString());
                jsonobj.put("uname", v.get(9).toString());
                jsonobj.put("dname", v.get(10).toString());
                jsonobj.put("pename", v.get(11).toString());
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }


//DELETE USERS

if (key.equals("DeleteUser")) {
        String uid = request.getParameter("uid");
        String sql="DELETE FROM `userregister` WHERE `userregister`.`uid`='" + uid + "'";
        String sql1="DELETE FROM `login` WHERE `login`.`uid`='" + uid + "'";
        String sql2="DELETE FROM `petdetails` WHERE `petdetails`.`uid`='" + uid + "'";
        int res2 = db.putData(sql);
        int res3 = db.putData(sql1);
        int res4 = db.putData(sql2);
        if (res2 > 0 && res3 > 0 && res4 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }


// ADD ADOPTION

if (key.equals("addAdop")) {
        String t = request.getParameter("type");
        String g = request.getParameter("gender");
        String b = request.getParameter("breed");
        String s = request.getParameter("size");
        String h = request.getParameter("health");
        String a = request.getParameter("age");
        String f = request.getParameter("fees");
        String  i= request.getParameter("image");
        String sql="INSERT INTO `adoption`(`adpettype`,`adgend`,`adbreed`,`adsize`,`adhealth`,`adage`,`adfees`,`adpic`)VALUES('"+t+"','"+g+"','"+b+"','"+s+"','"+h+"','"+a+"','"+f+"','"+i+"')";
        int res2 = db.putData(sql);
        if (res2 > 0) {
            out.print("success");
        } else {
            out.print("failed");

        }
    }



//VIEW ADOPTION REQUESTS
 
if (key.equals("AdminViewRequestAdop")) {
        String str3 = "SELECT `adoptionrequests`.*,`adoption`.`adpic` FROM `adoptionrequests`,`adoption` WHERE `adoptionrequests`.`adid`=`adoption`.`adid`";
        Iterator itr = db.getData(str3).iterator();
        JSONArray jsonarray = new JSONArray();
        if (itr.hasNext()) {
            while (itr.hasNext()) {
                Vector v = (Vector) itr.next();
                JSONObject jsonobj = new JSONObject();
                jsonobj.put("adreqid", v.get(0).toString());
                jsonobj.put("adoptid", v.get(1).toString());
                jsonobj.put("adreq_uid", v.get(2).toString());
                jsonobj.put("adreq_type", v.get(3).toString());
                jsonobj.put("adreq_breed", v.get(4).toString());
                jsonobj.put("adreq_reason", v.get(5).toString());
                jsonobj.put("adreq_total", v.get(6).toString());
                jsonobj.put("adreq_status", v.get(7).toString());
                jsonobj.put("accname", v.get(8).toString());
                jsonobj.put("accno", v.get(9).toString());
                jsonobj.put("cvv", v.get(10).toString());
                jsonobj.put("cardno", v.get(11).toString());
                jsonobj.put("expdate", v.get(12).toString());
                jsonobj.put("adopimg", v.get(13).toString());
       
                jsonarray.add(jsonobj);   
            }
            out.print(jsonarray);

            System.out.print(jsonarray);

        } else {
            out.println("failed");
        }
    }

 
      out.write("\n");
      out.write(" \n");
      out.write(" ");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
